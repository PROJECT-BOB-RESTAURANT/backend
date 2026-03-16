package com.bob.backend.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateMenuItemRequest {
    @NotNull
    private UUID folderId;

    @NotBlank
    @Size(max = 120)
    private String name;

    @NotNull
    @DecimalMin("0.00")
    private BigDecimal price;

    @PositiveOrZero
    private Integer sortOrder;
}

