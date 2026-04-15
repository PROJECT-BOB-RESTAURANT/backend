package com.bob.backend.service;

import com.bob.backend.dto.CreateOpeningHourOverrideRequest;
import com.bob.backend.dto.CreateOpeningHourRequest;
import com.bob.backend.dto.OpeningHourOverrideResponse;
import com.bob.backend.dto.OpeningHourResponse;
import com.bob.backend.dto.UpdateOpeningHourRequest;
import com.bob.backend.entity.OpeningHourOverrideEntity;
import com.bob.backend.entity.OpeningHourEntity;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.OpeningHourOverrideMapper;
import com.bob.backend.mapper.OpeningHourMapper;
import com.bob.backend.repository.OpeningHourOverrideRepository;
import com.bob.backend.repository.OpeningHourRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OpeningHourService {

    private final OpeningHourRepository openingHourRepository;
    private final OpeningHourOverrideRepository openingHourOverrideRepository;
    private final RestaurantService restaurantService;
    private final OpeningHourMapper openingHourMapper;
    private final OpeningHourOverrideMapper openingHourOverrideMapper;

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

}
