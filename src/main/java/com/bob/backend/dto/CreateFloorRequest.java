package com.bob.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateFloorRequest {
    @NotNull
    private UUID restaurantId;

    @NotBlank
    @Size(max = 120)
    private String name;

    @Positive
    private Integer width;

    @Positive
    private Integer height;

    @DecimalMin("0.40")
    @DecimalMax("2.50")
    private BigDecimal canvasZoom;
    private Integer canvasPosX;
    private Integer canvasPosY;
}


