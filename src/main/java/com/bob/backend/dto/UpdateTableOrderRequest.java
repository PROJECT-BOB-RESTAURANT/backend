package com.bob.backend.dto;

import com.bob.backend.model.TableOrderStatus;

import java.time.Instant;
import java.util.UUID;

public record UpdateTableOrderRequest(
        UUID workerId,
        TableOrderStatus status,
        Instant closedAt
) {
}
