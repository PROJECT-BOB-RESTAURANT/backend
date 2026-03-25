package com.bob.backend.mapper;

import com.bob.backend.dto.FloorResponse;
import com.bob.backend.entity.FloorEntity;
import org.springframework.stereotype.Component;

@Component
public class FloorMapper {

    public FloorResponse toResponse(FloorEntity entity) {
        return new FloorResponse(
                entity.getId(),
                entity.getRestaurant().getId(),
                entity.getName(),
                entity.getWidth(),
                entity.getHeight(),
                entity.getCanvasZoom(),
                entity.getCanvasPosX(),
                entity.getCanvasPosY(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
