package com.bob.backend.service;

import com.bob.backend.dto.CreateFloorRequest;
import com.bob.backend.dto.FloorResponse;
import com.bob.backend.dto.UpdateFloorRequest;
import com.bob.backend.entity.FloorEntity;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.FloorMapper;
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
    private final FloorMapper floorMapper;

    public List<FloorResponse> findByRestaurant(UUID restaurantId) {
        return floorRepository.findByRestaurantIdOrderByNameAsc(restaurantId)
                .stream().map(floorMapper::toResponse).toList();
    }

    public FloorResponse findById(UUID restaurantId, UUID floorId) {
        return floorMapper.toResponse(getOrThrow(restaurantId, floorId));
    }

    @Transactional
    public FloorResponse create(UUID restaurantId, CreateFloorRequest req) {
        var restaurant = restaurantService.getOrThrow(restaurantId);
        FloorEntity entity = new FloorEntity();
        entity.setRestaurant(restaurant);
        entity.setName(req.name());
        entity.setWidth(req.width());
        entity.setHeight(req.height());
        if (req.canvasZoom() != null) entity.setCanvasZoom(req.canvasZoom());
        if (req.canvasPosX() != null) entity.setCanvasPosX(req.canvasPosX());
        if (req.canvasPosY() != null) entity.setCanvasPosY(req.canvasPosY());
        return floorMapper.toResponse(floorRepository.save(entity));
    }

    @Transactional
    public FloorResponse update(UUID restaurantId, UUID floorId, UpdateFloorRequest req) {
        FloorEntity entity = getOrThrow(restaurantId, floorId);
        if (req.name() != null) entity.setName(req.name());
        if (req.width() != null) entity.setWidth(req.width());
        if (req.height() != null) entity.setHeight(req.height());
        if (req.canvasZoom() != null) entity.setCanvasZoom(req.canvasZoom());
        if (req.canvasPosX() != null) entity.setCanvasPosX(req.canvasPosX());
        if (req.canvasPosY() != null) entity.setCanvasPosY(req.canvasPosY());
        return floorMapper.toResponse(floorRepository.save(entity));
    }

    @Transactional
    public void delete(UUID restaurantId, UUID floorId) {
        getOrThrow(restaurantId, floorId);
        floorRepository.deleteById(floorId);
    }

    FloorEntity getOrThrow(UUID restaurantId, UUID floorId) {
        return floorRepository.findByIdAndRestaurantId(floorId, restaurantId)
                .orElseThrow(() -> new NotFoundException("Floor not found: " + floorId));
    }

}
