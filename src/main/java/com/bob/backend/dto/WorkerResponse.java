package com.bob.backend.dto;

import com.bob.backend.model.WorkerRole;

import java.time.Instant;
import java.util.UUID;

public record WorkerResponse(
        UUID id,
        UUID restaurantId,
        UUID userId,
        String name,
        WorkerRole role,
        Instant createdAt
) {
}
