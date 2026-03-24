package com.bob.backend.mapper;

import com.bob.backend.dto.FloorObjectResponse;
import com.bob.backend.entity.FloorObjectEntity;
import org.springframework.stereotype.Component;

@Component
public class FloorObjectMapper {

    public FloorObjectResponse toResponse(FloorObjectEntity entity) {
        return new FloorObjectResponse(
                entity.getId(),
                entity.getFloor().getId(),
                entity.getType(),
                entity.getX(),
                entity.getY(),
                entity.getWidth(),
                entity.getHeight(),
                entity.getRotation(),
                entity.getScaleX(),
                entity.getScaleY(),
                entity.getMetadata(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
