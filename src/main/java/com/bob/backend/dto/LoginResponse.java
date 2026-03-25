package com.bob.backend.dto;

import com.bob.backend.model.UserRole;

import java.util.UUID;

public record LoginResponse(
        UUID id,
        String username,
        UserRole role
) {
}

