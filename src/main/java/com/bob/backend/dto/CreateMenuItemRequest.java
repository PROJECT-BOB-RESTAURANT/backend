package com.bob.backend.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateMenuItemRequest(
        @NotNull
        UUID folderId,
        @NotBlank
        @Size(max = 120)
        String name,
        @NotNull
        @DecimalMin("0.00")
        BigDecimal price,
        @PositiveOrZero
        Integer sortOrder
) {
}
