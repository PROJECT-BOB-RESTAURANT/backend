package com.bob.backend.dto;

import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record UpdateFloorObjectRequest(
        @NullOrNotBlank
        @Size(max = 50)
        String type,
        Integer x,
        Integer y,
        @Positive
        Integer width,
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
