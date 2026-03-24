package com.bob.backend.dto;

import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateMenuItemRequest {
    @NullOrNotBlank
    @Size(max = 120)
    private String name;

    @DecimalMin("0.00")
    private BigDecimal price;

    @PositiveOrZero
    private Integer sortOrder;
}
