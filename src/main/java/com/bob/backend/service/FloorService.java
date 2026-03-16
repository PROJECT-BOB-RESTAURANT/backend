package com.bob.backend.service;

import com.bob.backend.dto.CreateFloorRequest;
import com.bob.backend.dto.FloorResponse;
import com.bob.backend.dto.UpdateFloorRequest;
import com.bob.backend.entity.FloorEntity;
import com.bob.backend.exception.NotFoundException;
import com.bob.backend.repository.FloorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FloorService {

    private final FloorRepository floorRepository;
    private final RestaurantService restaurantService;

    public List<FloorResponse> findByRestaurant(UUID restaurantId) {
        return floorRepository.findByRestaurantIdOrderByNameAsc(restaurantId)
                .stream().map(this::toResponse).toList();
    }

    public FloorResponse findById(UUID restaurantId, UUID floorId) {
        return toResponse(getOrThrow(restaurantId, floorId));
    }

    @Transactional
    public FloorResponse create(CreateFloorRequest req) {
        var restaurant = restaurantService.getOrThrow(req.getRestaurantId());
        FloorEntity entity = new FloorEntity();
        entity.setRestaurant(restaurant);
        entity.setName(req.getName());
        entity.setWidth(req.getWidth());
        entity.setHeight(req.getHeight());
        if (req.getCanvasZoom() != null) entity.setCanvasZoom(req.getCanvasZoom());
        if (req.getCanvasPosX() != null) entity.setCanvasPosX(req.getCanvasPosX());
        if (req.getCanvasPosY() != null) entity.setCanvasPosY(req.getCanvasPosY());
        return toResponse(floorRepository.save(entity));
    }

    @Transactional
    public FloorResponse update(UUID restaurantId, UUID floorId, UpdateFloorRequest req) {
        FloorEntity entity = getOrThrow(restaurantId, floorId);
        if (req.getName() != null) entity.setName(req.getName());
        if (req.getWidth() != null) entity.setWidth(req.getWidth());
        if (req.getHeight() != null) entity.setHeight(req.getHeight());
        if (req.getCanvasZoom() != null) entity.setCanvasZoom(req.getCanvasZoom());
        if (req.getCanvasPosX() != null) entity.setCanvasPosX(req.getCanvasPosX());
        if (req.getCanvasPosY() != null) entity.setCanvasPosY(req.getCanvasPosY());
        return toResponse(floorRepository.save(entity));
    }

    @Transactional
    public void delete(UUID restaurantId, UUID floorId) {
        getOrThrow(restaurantId, floorId);
        floorRepository.deleteById(floorId);
    }

    // package-visible for use by child services
    FloorEntity getOrThrow(UUID restaurantId, UUID floorId) {
        return floorRepository.findByIdAndRestaurantId(floorId, restaurantId)
                .orElseThrow(() -> new NotFoundException("Floor not found: " + floorId));
    }

    private FloorResponse toResponse(FloorEntity e) {
        return new FloorResponse(
                e.getId(),
                e.getRestaurant().getId(),
                e.getName(),
                e.getWidth(),
                e.getHeight(),
                e.getCanvasZoom(),
                e.getCanvasPosX(),
                e.getCanvasPosY(),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }
}

