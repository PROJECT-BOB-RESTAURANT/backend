package com.bob.backend.dto;

import com.bob.backend.model.TableOrderLineStatus;
import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateTableOrderLineRequest(
        @NullOrNotBlank
        @Size(max = 120)
        String itemName,
        @Positive
        Integer quantity,
        @DecimalMin("0.00")
        BigDecimal unitPrice,
        String note,
        UUID placedByWorkerId,
        @Size(max = 120)
        String placedByWorkerNameSnapshot,
        TableOrderLineStatus status
) {
}
