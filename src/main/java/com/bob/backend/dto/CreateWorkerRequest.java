package com.bob.backend.dto;

import com.bob.backend.model.WorkerRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateWorkerRequest {
    @NotNull
    private UUID restaurantId;

    @NotBlank
    @Size(max = 120)
    private String name;

    @NotNull
    private WorkerRole role;
}

