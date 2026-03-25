package com.bob.backend.dto;

import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record UpdateMenuItemRequest(
        @NullOrNotBlank
        @Size(max = 120)
        String name,
        @DecimalMin("0.00")
        BigDecimal price,
        @PositiveOrZero
        Integer sortOrder
) {
}
