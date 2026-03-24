package com.bob.backend.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateFloorObjectRequest(
        @NotBlank
        @Size(max = 50)
        String type,
        @NotNull
        Integer x,
        @NotNull
        Integer y,
        @NotNull
        @Positive
        Integer width,
        @NotNull
        @Positive
        Integer height,
        BigDecimal rotation,
        @DecimalMin("0.4")
        @DecimalMax("5.0")
        BigDecimal scaleX,
        @DecimalMin("0.4")
        @DecimalMax("5.0")
        BigDecimal scaleY,
        String metadata
) {
}
