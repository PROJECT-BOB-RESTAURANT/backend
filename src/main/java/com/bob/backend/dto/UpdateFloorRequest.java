package com.bob.backend.dto;

import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record UpdateFloorRequest(
        @NullOrNotBlank
        @Size(max = 120)
        String name,
        @Positive
        Integer width,
        @Positive
        Integer height,
        @DecimalMin("0.40")
        @DecimalMax("2.50")
        BigDecimal canvasZoom,
        Integer canvasPosX,
        Integer canvasPosY
) {
}
