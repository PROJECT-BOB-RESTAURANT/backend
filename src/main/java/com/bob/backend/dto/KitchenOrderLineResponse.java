package com.bob.backend.dto;

import com.bob.backend.model.TableOrderLineStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record KitchenOrderLineResponse(
        UUID id,
        UUID tableOrderId,
        UUID tableObjectId,
        UUID floorId,
        String floorName,
        String itemName,
        int quantity,
        BigDecimal unitPrice,
        String note,
        UUID placedByWorkerId,
        String placedByWorkerNameSnapshot,
        TableOrderLineStatus status,
        Instant statusUpdatedAt,
        Instant inProgressAt,
        Instant inPrepAt,
        Instant readyForServerAt,
        Instant servedAt,
        Instant createdAt
) {
}
