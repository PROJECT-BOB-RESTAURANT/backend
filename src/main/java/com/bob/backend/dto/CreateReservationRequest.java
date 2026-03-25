package com.bob.backend.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.UUID;

public record CreateReservationRequest(
        @NotNull
        UUID tableObjectId,
        @NotBlank
        @Size(max = 120)
        String guestName,
        @NotNull
        @Positive
        Integer partySize,
        @NotNull
        Instant startAt,
        @NotNull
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
