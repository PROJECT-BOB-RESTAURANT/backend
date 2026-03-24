package com.bob.backend.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record FloorResponse(
        UUID id,
        UUID restaurantId,
        String name,
        Integer width,
        Integer height,
        BigDecimal canvasZoom,
        int canvasPosX,
        int canvasPosY,
        Instant createdAt,
        Instant updatedAt
) {
}
