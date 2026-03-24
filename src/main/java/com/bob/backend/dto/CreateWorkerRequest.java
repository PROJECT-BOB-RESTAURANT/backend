package com.bob.backend.dto;

import com.bob.backend.model.WorkerRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateWorkerRequest(
        @NotBlank
        @Size(max = 120)
        String name,
        @NotNull
        WorkerRole role
) {
}
