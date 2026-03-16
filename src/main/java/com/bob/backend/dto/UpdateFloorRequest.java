package com.bob.backend.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateFloorRequest {
    @Pattern(regexp = ".*\\S.*")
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



