package com.bob.backend.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record MenuItemResponse(
        UUID id,
        UUID folderId,
        String name,
        BigDecimal price,
        int sortOrder,
        Instant createdAt
) {
}
