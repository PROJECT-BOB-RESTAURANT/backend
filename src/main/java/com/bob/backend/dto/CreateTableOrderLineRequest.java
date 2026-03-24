package com.bob.backend.dto;

import com.bob.backend.model.TableOrderLineStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateTableOrderLineRequest(
        @NotBlank
        @Size(max = 120)
        String itemName,
        @NotNull
        @Positive
        Integer quantity,
        @NotNull
        @DecimalMin("0.00")
        BigDecimal unitPrice,
        String note,
        UUID placedByWorkerId,
        @Size(max = 120)
        String placedByWorkerNameSnapshot,
        TableOrderLineStatus status
) {
}
