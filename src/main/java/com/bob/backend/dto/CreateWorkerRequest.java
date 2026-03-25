package com.bob.backend.dto;

import com.bob.backend.model.WorkerRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateWorkerRequest(
        @NotNull(message = "User ID cannot be null")
        UUID userId,

        @NotBlank(message = "Worker name cannot be blank")
        @Size(min = 1, max = 120, message = "Worker name must be between 1 and 120 characters")
        String name,

        @NotNull(message = "Worker role cannot be null")
        WorkerRole role
) {
}
