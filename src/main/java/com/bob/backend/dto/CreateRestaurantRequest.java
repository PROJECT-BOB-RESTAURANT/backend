package com.bob.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public record CreateRestaurantRequest(
        @NotBlank
        @Size(max = 120)
        String name
) {
}
