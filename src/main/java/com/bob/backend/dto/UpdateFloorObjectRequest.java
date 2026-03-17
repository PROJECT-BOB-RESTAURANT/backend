package com.bob.backend.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateFloorObjectRequest {
    @Pattern(regexp = ".*\\S.*")
    @Size(max = 50)
    private String type;

    private Integer x;
    private Integer y;

    @Positive
    private Integer width;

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



