package com.bob.backend.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record OpeningHourOverrideResponse(
        UUID id,
        UUID restaurantId,
        LocalDate serviceDate,
        LocalTime openTime,
        LocalTime closeTime,
        boolean closed
) {
}
