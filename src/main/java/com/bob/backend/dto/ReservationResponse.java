package com.bob.backend.dto;

import java.time.Instant;
import java.util.UUID;

public record ReservationResponse(
        UUID id,
        UUID tableObjectId,
        String guestName,
        int partySize,
        Instant startAt,
        Instant endAt,
        String note,
        Instant createdAt
) {
}
