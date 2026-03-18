package com.bob.backend.service;

import com.bob.backend.dto.CreateFloorObjectRequest;
import com.bob.backend.dto.FloorObjectResponse;
import com.bob.backend.dto.UpdateFloorObjectRequest;
import com.bob.backend.entity.FloorObjectEntity;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.repository.FloorObjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FloorObjectService {

        public static final Set<String> TABLE_TYPES = Set.of(
            "square_table",
            "round_table",
            "large_table",
            "TABLE",
            "table"
        );

    private final FloorObjectRepository floorObjectRepository;
    private final FloorService floorService;

    public List<FloorObjectResponse> findByFloor(UUID restaurantId, UUID floorId) {
        floorService.getOrThrow(restaurantId, floorId);
        return floorObjectRepository.findByFloorId(floorId)
                .stream().map(this::toResponse).toList();
    }

    public FloorObjectResponse findById(UUID restaurantId, UUID floorId, UUID objectId) {
        floorService.getOrThrow(restaurantId, floorId);
        return toResponse(getOrThrow(floorId, objectId));
    }

    @Transactional
    public FloorObjectResponse create(UUID restaurantId, CreateFloorObjectRequest req) {
        var floor = floorService.getOrThrow(restaurantId, req.getFloorId());
        FloorObjectEntity entity = new FloorObjectEntity();
        entity.setFloor(floor);
        entity.setType(req.getType());
        entity.setX(req.getX());
        entity.setY(req.getY());
        entity.setWidth(req.getWidth());
        entity.setHeight(req.getHeight());
        if (req.getRotation() != null) entity.setRotation(req.getRotation());
        if (req.getScaleX() != null) entity.setScaleX(req.getScaleX());
        if (req.getScaleY() != null) entity.setScaleY(req.getScaleY());
        if (req.getMetadata() != null) entity.setMetadata(req.getMetadata());
        return toResponse(floorObjectRepository.save(entity));
    }

    @Transactional
    public FloorObjectResponse update(UUID restaurantId, UUID floorId, UUID objectId, UpdateFloorObjectRequest req) {
        floorService.getOrThrow(restaurantId, floorId);
        FloorObjectEntity entity = getOrThrow(floorId, objectId);
        if (req.getType() != null) entity.setType(req.getType());
        if (req.getX() != null) entity.setX(req.getX());
        if (req.getY() != null) entity.setY(req.getY());
        if (req.getWidth() != null) entity.setWidth(req.getWidth());
        if (req.getHeight() != null) entity.setHeight(req.getHeight());
        if (req.getRotation() != null) entity.setRotation(req.getRotation());
        if (req.getScaleX() != null) entity.setScaleX(req.getScaleX());
        if (req.getScaleY() != null) entity.setScaleY(req.getScaleY());
        if (req.getMetadata() != null) entity.setMetadata(req.getMetadata());
        return toResponse(floorObjectRepository.save(entity));
    }

    @Transactional
    public void delete(UUID restaurantId, UUID floorId, UUID objectId) {
        floorService.getOrThrow(restaurantId, floorId);
        getOrThrow(floorId, objectId);
        floorObjectRepository.deleteById(objectId);
    }

    @Transactional
    public List<FloorObjectResponse> bulkUpsert(UUID restaurantId, UUID floorId, List<CreateFloorObjectRequest> requests) {
        requests.forEach(r -> r.setFloorId(floorId));
        return requests.stream()
                .map(r -> create(restaurantId, r))
                .toList();
    }

    FloorObjectEntity getOrThrow(UUID floorId, UUID objectId) {
        return floorObjectRepository.findByIdAndFloorId(objectId, floorId)
                .orElseThrow(() -> new NotFoundException("Floor object not found: " + objectId));
    }

    FloorObjectEntity getOrThrow(UUID objectId) {
        return floorObjectRepository.findById(objectId)
                .orElseThrow(() -> new NotFoundException("Floor object not found: " + objectId));
    }

    private FloorObjectResponse toResponse(FloorObjectEntity e) {
        return new FloorObjectResponse(
                e.getId(),
                e.getFloor().getId(),
                e.getType(),
                e.getX(),
                e.getY(),
                e.getWidth(),
                e.getHeight(),
                e.getRotation(),
                e.getScaleX(),
                e.getScaleY(),
                e.getMetadata(),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }
}

