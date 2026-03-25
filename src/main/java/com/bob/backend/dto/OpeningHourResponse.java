package com.bob.backend.dto;

import java.time.LocalTime;
import java.util.UUID;

public record OpeningHourResponse(
        UUID id,
        UUID restaurantId,
        short dayOfWeek,
        LocalTime openTime,
        LocalTime closeTime,
        boolean closed
) {
}
