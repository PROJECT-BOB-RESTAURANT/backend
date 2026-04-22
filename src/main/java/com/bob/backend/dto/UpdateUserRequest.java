package com.bob.backend.dto;

import com.bob.backend.model.UserRole;
import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUserRequest(
        @NullOrNotBlank(message = "Name cannot be blank")
        @Size(max = 120, message = "Name must be at most 120 characters")
        String name,

        @Size(min = 3, max = 120, message = "Username must be between 3 and 120 characters")
        String username,

        @Size(min = 6, max = 255, message = "Password must be between 6 and 255 characters")
        String password,

        UserRole role
) {
}

