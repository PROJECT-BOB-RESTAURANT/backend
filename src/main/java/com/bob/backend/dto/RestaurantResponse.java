package com.bob.backend.dto;

import java.time.Instant;
import java.util.UUID;

public record RestaurantResponse(
        UUID id,
        String name,
        Instant createdAt,
        Instant updatedAt
) {
}
