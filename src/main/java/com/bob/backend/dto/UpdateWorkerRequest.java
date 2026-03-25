package com.bob.backend.dto;

import com.bob.backend.model.WorkerRole;
import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.Size;

public record UpdateWorkerRequest(
        @NullOrNotBlank
        @Size(max = 120)
        String name,
        WorkerRole role
) {
}
