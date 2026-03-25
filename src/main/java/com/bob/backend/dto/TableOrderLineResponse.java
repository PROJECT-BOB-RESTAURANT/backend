package com.bob.backend.dto;

import com.bob.backend.model.TableOrderLineStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TableOrderLineResponse(
        UUID id,
        UUID tableOrderId,
        String itemName,
        int quantity,
        BigDecimal unitPrice,
        String note,
        UUID placedByWorkerId,
        String placedByWorkerNameSnapshot,
        TableOrderLineStatus status,
        Instant createdAt
) {
}
