package com.bob.backend.service;

import com.bob.backend.dto.CreateOpeningHourRequest;
import com.bob.backend.dto.OpeningHourResponse;
import com.bob.backend.dto.UpdateOpeningHourRequest;
import com.bob.backend.entity.OpeningHourEntity;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.repository.OpeningHourRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OpeningHourService {

    private final OpeningHourRepository openingHourRepository;
    private final RestaurantService restaurantService;

    public List<OpeningHourResponse> findByRestaurant(UUID restaurantId) {
        return openingHourRepository.findByRestaurantIdOrderByDayOfWeekAsc(restaurantId)
                .stream().map(this::toResponse).toList();
    }

    public OpeningHourResponse findByRestaurantAndDay(UUID restaurantId, short dayOfWeek) {
        return openingHourRepository.findByRestaurantIdAndDayOfWeek(restaurantId, dayOfWeek)
                .map(this::toResponse)
                .orElseThrow(() -> new NotFoundException(
                        "Opening hour not found for restaurant " + restaurantId + " day " + dayOfWeek));
    }

    @Transactional
    public OpeningHourResponse upsert(CreateOpeningHourRequest req) {
        var restaurant = restaurantService.getOrThrow(req.getRestaurantId());
        OpeningHourEntity entity = openingHourRepository
                .findByRestaurantIdAndDayOfWeek(req.getRestaurantId(), req.getDayOfWeek())
                .orElseGet(OpeningHourEntity::new);
        entity.setRestaurant(restaurant);
        entity.setDayOfWeek(req.getDayOfWeek());
        entity.setOpenTime(req.getOpenTime());
        entity.setCloseTime(req.getCloseTime());
        if (req.getClosed() != null) entity.setClosed(req.getClosed());
        return toResponse(openingHourRepository.save(entity));
    }

    @Transactional
    public List<OpeningHourResponse> bulkUpsertWeekly(UUID restaurantId, List<CreateOpeningHourRequest> requests) {
        requests.forEach(r -> r.setRestaurantId(restaurantId));
        return requests.stream()
                .map(this::upsert)
                .toList();
    }

    @Transactional
    public OpeningHourResponse update(UUID id, UpdateOpeningHourRequest req) {
        OpeningHourEntity entity = openingHourRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Opening hour not found: " + id));
        if (req.getDayOfWeek() != null) entity.setDayOfWeek(req.getDayOfWeek());
        if (req.getOpenTime() != null) entity.setOpenTime(req.getOpenTime());
        if (req.getCloseTime() != null) entity.setCloseTime(req.getCloseTime());
        if (req.getClosed() != null) entity.setClosed(req.getClosed());
        return toResponse(openingHourRepository.save(entity));
    }

    @Transactional
    public void deleteByRestaurant(UUID restaurantId) {
        restaurantService.getOrThrow(restaurantId);
        openingHourRepository.deleteByRestaurantId(restaurantId);
    }

    private OpeningHourResponse toResponse(OpeningHourEntity e) {
        return new OpeningHourResponse(
                e.getId(),
                e.getRestaurant().getId(),
                e.getDayOfWeek(),
                e.getOpenTime(),
                e.getCloseTime(),
                e.isClosed()
        );
    }
}

