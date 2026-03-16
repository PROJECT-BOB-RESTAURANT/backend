package com.bob.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateFloorObjectRequest {
    @NotNull
    private UUID floorId;

    @NotBlank
    @Size(max = 50)
    private String type;

    @NotNull
    private Integer x;

    @NotNull
    private Integer y;

    @NotNull
    @Positive
    private Integer width;

    @NotNull
    @Positive
    private Integer height;

    private BigDecimal rotation;
    @DecimalMin("0.4")
    @DecimalMax("5.0")
    private BigDecimal scaleX;

    @DecimalMin("0.4")
    @DecimalMax("5.0")
    private BigDecimal scaleY;
    private String metadata;
}


