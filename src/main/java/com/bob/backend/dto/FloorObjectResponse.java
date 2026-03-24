package com.bob.backend.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record FloorObjectResponse(
        UUID id,
        UUID floorId,
        String type,
        int x,
        int y,
        int width,
        int height,
        BigDecimal rotation,
        BigDecimal scaleX,
        BigDecimal scaleY,
        String metadata,
        Instant createdAt,
        Instant updatedAt
) {
}
