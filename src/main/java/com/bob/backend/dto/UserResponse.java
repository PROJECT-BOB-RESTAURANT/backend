package com.bob.backend.dto;

import com.bob.backend.model.UserRole;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String username,
        UserRole role,
        Instant createdAt
) {
}


