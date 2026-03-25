package com.bob.backend.dto;

import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.Size;
public record UpdateRestaurantRequest(
        @NullOrNotBlank
        @Size(max = 120)
        String name
) {
}
