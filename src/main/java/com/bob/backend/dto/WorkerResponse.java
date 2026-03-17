package com.bob.backend.dto;

import com.bob.backend.model.WorkerRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkerResponse {
    private UUID id;
    private UUID restaurantId;
    private String name;
    private WorkerRole role;
    private Instant createdAt;
}

