package com.bob.backend.dto;

import java.time.Instant;
import java.util.UUID;

public record MenuFolderResponse(
        UUID id,
        UUID restaurantId,
        UUID parentFolderId,
        String name,
        int sortOrder,
        Instant createdAt
) {
}
