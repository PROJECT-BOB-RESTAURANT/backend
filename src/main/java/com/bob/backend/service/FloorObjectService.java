package com.bob.backend.service;

import com.bob.backend.dto.CreateFloorObjectRequest;
import com.bob.backend.dto.FloorObjectResponse;
import com.bob.backend.dto.UpdateFloorObjectRequest;
import com.bob.backend.entity.FloorObjectEntity;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.FloorObjectMapper;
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
    private final FloorObjectMapper floorObjectMapper;

    public List<FloorObjectResponse> findByFloor(UUID restaurantId, UUID floorId) {
        floorService.getOrThrow(restaurantId, floorId);
        return floorObjectRepository.findByFloorId(floorId)
                .stream().map(floorObjectMapper::toResponse).toList();
    }

    public FloorObjectResponse findById(UUID restaurantId, UUID floorId, UUID objectId) {
        floorService.getOrThrow(restaurantId, floorId);
        return floorObjectMapper.toResponse(getOrThrow(floorId, objectId));
    }

    @Transactional
    public FloorObjectResponse create(UUID restaurantId, UUID floorId, CreateFloorObjectRequest req) {
        var floor = floorService.getOrThrow(restaurantId, floorId);
        FloorObjectEntity entity = new FloorObjectEntity();
        entity.setFloor(floor);
        entity.setType(req.type());
        entity.setX(req.x());
        entity.setY(req.y());
        entity.setWidth(req.width());
        entity.setHeight(req.height());
        if (req.rotation() != null) entity.setRotation(req.rotation());
        if (req.scaleX() != null) entity.setScaleX(req.scaleX());
        if (req.scaleY() != null) entity.setScaleY(req.scaleY());
        if (req.metadata() != null) entity.setMetadata(req.metadata());
        return floorObjectMapper.toResponse(floorObjectRepository.save(entity));
    }

    @Transactional
    public FloorObjectResponse update(UUID restaurantId, UUID floorId, UUID objectId, UpdateFloorObjectRequest req) {
        floorService.getOrThrow(restaurantId, floorId);
        FloorObjectEntity entity = getOrThrow(floorId, objectId);
        if (req.type() != null) entity.setType(req.type());
        if (req.x() != null) entity.setX(req.x());
        if (req.y() != null) entity.setY(req.y());
        if (req.width() != null) entity.setWidth(req.width());
        if (req.height() != null) entity.setHeight(req.height());
        if (req.rotation() != null) entity.setRotation(req.rotation());
        if (req.scaleX() != null) entity.setScaleX(req.scaleX());
        if (req.scaleY() != null) entity.setScaleY(req.scaleY());
        if (req.metadata() != null) entity.setMetadata(req.metadata());
        return floorObjectMapper.toResponse(floorObjectRepository.save(entity));
    }

    @Transactional
    public void delete(UUID restaurantId, UUID floorId, UUID objectId) {
        floorService.getOrThrow(restaurantId, floorId);
        getOrThrow(floorId, objectId);
        floorObjectRepository.deleteById(objectId);
    }

    @Transactional
    public List<FloorObjectResponse> bulkUpsert(UUID restaurantId, UUID floorId, List<CreateFloorObjectRequest> requests) {
        return requests.stream()
                .map(r -> create(restaurantId, floorId, r))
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

}
