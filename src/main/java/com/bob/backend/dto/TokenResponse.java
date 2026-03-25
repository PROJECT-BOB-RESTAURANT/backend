package com.bob.backend.dto;

import com.bob.backend.model.UserRole;

import java.time.Instant;
import java.util.UUID;

public record TokenResponse(
        String token,
        String tokenType,
        Instant expiresAt,
        UUID userId,
        String username,
        UserRole role
) {
}

