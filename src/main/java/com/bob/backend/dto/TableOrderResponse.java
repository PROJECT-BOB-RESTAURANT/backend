package com.bob.backend.dto;

import com.bob.backend.model.TableOrderStatus;

import java.time.Instant;
import java.util.UUID;

public record TableOrderResponse(
        UUID id,
        UUID tableObjectId,
        UUID workerId,
        TableOrderStatus status,
        Instant createdAt,
        Instant closedAt
) {
}
