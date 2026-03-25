package com.bob.backend.dto;

import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record UpdateReservationRequest(
        @NullOrNotBlank
        @Size(max = 120)
        String guestName,
        @Positive
        Integer partySize,
        Instant startAt,
        Instant endAt,
        String note
) {

    @AssertTrue(message = "endAt must be after startAt")
    public boolean isReservationIntervalValid() {
        if (startAt == null || endAt == null) {
            return true;
        }
        return endAt.isAfter(startAt);
    }
}
