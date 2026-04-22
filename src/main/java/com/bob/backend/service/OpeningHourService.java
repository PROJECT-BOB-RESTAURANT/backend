package com.bob.backend.service;

import com.bob.backend.dto.CreateOpeningHourOverrideRequest;
import com.bob.backend.dto.CreateOpeningHourRequest;
import com.bob.backend.dto.OpeningHourOverrideResponse;
import com.bob.backend.dto.OpeningHourResponse;
import com.bob.backend.dto.UpdateOpeningHourRequest;
import com.bob.backend.entity.OpeningHourOverrideEntity;
import com.bob.backend.entity.OpeningHourEntity;
import com.bob.backend.exception.custom.ConflictException;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.OpeningHourOverrideMapper;
import com.bob.backend.mapper.OpeningHourMapper;
import com.bob.backend.repository.OpeningHourOverrideRepository;
import com.bob.backend.repository.OpeningHourRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OpeningHourService {

    private static final ZoneId RESERVATION_TIME_ZONE = ZoneId.systemDefault();
    private final OpeningHourRepository openingHourRepository;
    private final OpeningHourOverrideRepository openingHourOverrideRepository;
    private final RestaurantService restaurantService;
    private final OpeningHourMapper openingHourMapper;
    private final OpeningHourOverrideMapper openingHourOverrideMapper;

    public void validateReservationWindow(UUID restaurantId, Instant startAt, Instant endAt) {
        if (!endAt.isAfter(startAt)) {
            throw new ConflictException("Reservation end time must be after start time");
        }

        var startDateTime = startAt.atZone(RESERVATION_TIME_ZONE).toLocalDateTime();
        var endDateTime = endAt.atZone(RESERVATION_TIME_ZONE).toLocalDateTime();

        LocalDate startServiceDate = startDateTime.toLocalDate();
        List<ReservationOpeningWindow> candidateWindows = new ArrayList<>();
        candidateWindows.addAll(resolveReservationOpeningWindows(restaurantId, startServiceDate));
        candidateWindows.addAll(resolveReservationOpeningWindows(restaurantId, startServiceDate.minusDays(1)));

        boolean hasOpenWindow = false;
        for (ReservationOpeningWindow window : candidateWindows) {
            if (window.closed()) {
                continue;
            }
            if (!window.windowEnd().isAfter(window.windowStart())) {
                continue;
            }

            hasOpenWindow = true;

            if (!startDateTime.isBefore(window.windowStart())
                    && !endDateTime.isAfter(window.windowEnd())) {
                return;
            }
        }

        if (!hasOpenWindow) {
            throw new ConflictException("Restaurant is closed for the selected reservation date");
        }

        throw new ConflictException("Reservation must be within restaurant opening hours for the selected time window");
    }

    public List<OpeningHourResponse> findByRestaurant(UUID restaurantId) {
        return openingHourRepository.findByRestaurantIdOrderByDayOfWeekAsc(restaurantId)
                .stream().map(openingHourMapper::toResponse).toList();
    }

    public OpeningHourResponse findByRestaurantAndDay(UUID restaurantId, short dayOfWeek) {
        return openingHourRepository.findByRestaurantIdAndDayOfWeek(restaurantId, dayOfWeek)
                .map(openingHourMapper::toResponse)
                .orElseThrow(() -> new NotFoundException(
                        "Opening hour not found for restaurant " + restaurantId + " day " + dayOfWeek));
    }

    public List<OpeningHourOverrideResponse> findOverridesByRestaurant(UUID restaurantId) {
        restaurantService.getOrThrow(restaurantId);

        return openingHourOverrideRepository.findByRestaurantIdOrderByServiceDateAsc(restaurantId)
                .stream()
                .map(openingHourOverrideMapper::toResponse)
                .toList();
    }

    @Transactional
    public OpeningHourResponse upsert(UUID restaurantId, CreateOpeningHourRequest req) {
        var restaurant = restaurantService.getOrThrow(restaurantId);
        OpeningHourEntity entity = openingHourRepository
                .findByRestaurantIdAndDayOfWeek(restaurantId, req.dayOfWeek())
                .orElseGet(OpeningHourEntity::new);
        entity.setRestaurant(restaurant);
        entity.setDayOfWeek(req.dayOfWeek());
        entity.setOpenTime(req.openTime());
        entity.setCloseTime(req.closeTime());
        if (req.closed() != null) entity.setClosed(req.closed());
        return openingHourMapper.toResponse(openingHourRepository.save(entity));
    }

    @Transactional
    public OpeningHourOverrideResponse upsertOverride(UUID restaurantId, LocalDate serviceDate, CreateOpeningHourOverrideRequest req) {
        var restaurant = restaurantService.getOrThrow(restaurantId);

        OpeningHourOverrideEntity entity = openingHourOverrideRepository
                .findByRestaurantIdAndServiceDate(restaurantId, serviceDate)
                .orElseGet(OpeningHourOverrideEntity::new);

        entity.setRestaurant(restaurant);
        entity.setServiceDate(serviceDate);
        entity.setOpenTime(req.openTime());
        entity.setCloseTime(req.closeTime());
        if (req.closed() != null) {
            entity.setClosed(req.closed());
        }

        return openingHourOverrideMapper.toResponse(openingHourOverrideRepository.save(entity));
    }

    @Transactional
    public void deleteOverride(UUID restaurantId, LocalDate serviceDate) {
        restaurantService.getOrThrow(restaurantId);
        openingHourOverrideRepository.deleteByRestaurantIdAndServiceDate(restaurantId, serviceDate);
    }

    @Transactional
    public List<OpeningHourResponse> bulkUpsertWeekly(UUID restaurantId, List<CreateOpeningHourRequest> requests) {
        return requests.stream()
                .map(r -> upsert(restaurantId, r))
                .toList();
    }

    @Transactional
    public OpeningHourResponse update(UUID id, UpdateOpeningHourRequest req) {
        OpeningHourEntity entity = openingHourRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Opening hour not found: " + id));
        if (req.dayOfWeek() != null) entity.setDayOfWeek(req.dayOfWeek());
        if (req.openTime() != null) entity.setOpenTime(req.openTime());
        if (req.closeTime() != null) entity.setCloseTime(req.closeTime());
        if (req.closed() != null) entity.setClosed(req.closed());
        return openingHourMapper.toResponse(openingHourRepository.save(entity));
    }

    @Transactional
    public void deleteByRestaurant(UUID restaurantId) {
        restaurantService.getOrThrow(restaurantId);
        openingHourRepository.deleteByRestaurantId(restaurantId);
        openingHourOverrideRepository.deleteByRestaurantId(restaurantId);
    }

    private Optional<EffectiveOpening> resolveEffectiveOpening(UUID restaurantId, LocalDate serviceDate) {
        Optional<OpeningHourOverrideEntity> override =
                openingHourOverrideRepository.findByRestaurantIdAndServiceDate(restaurantId, serviceDate);

        if (override.isPresent()) {
            var entity = override.get();
            return Optional.of(new EffectiveOpening(entity.getOpenTime(), entity.getCloseTime(), entity.isClosed()));
        }

        short dayOfWeek = (short) serviceDate.getDayOfWeek().getValue();
        return openingHourRepository.findByRestaurantIdAndDayOfWeek(restaurantId, dayOfWeek)
                .map(entity -> new EffectiveOpening(entity.getOpenTime(), entity.getCloseTime(), entity.isClosed()));
    }

    private List<ReservationOpeningWindow> resolveReservationOpeningWindows(UUID restaurantId, LocalDate serviceDate) {
        return resolveEffectiveOpening(restaurantId, serviceDate)
                .map(opening -> List.of(toReservationOpeningWindow(serviceDate, opening)))
                .orElseGet(List::of);
    }

    private ReservationOpeningWindow toReservationOpeningWindow(LocalDate serviceDate, EffectiveOpening opening) {
        LocalDateTime windowStart = serviceDate.atTime(opening.openTime());
        boolean overnight = opening.closeTime().isBefore(opening.openTime());
        LocalDate endDate = overnight ? serviceDate.plusDays(1) : serviceDate;
        LocalDateTime windowEnd = endDate.atTime(opening.closeTime());

        return new ReservationOpeningWindow(
                opening.closed(),
                windowStart,
                windowEnd
        );
    }

    private record EffectiveOpening(LocalTime openTime, LocalTime closeTime, boolean closed) {
    }

    private record ReservationOpeningWindow(
            boolean closed,
            LocalDateTime windowStart,
            LocalDateTime windowEnd
    ) {
    }

}
