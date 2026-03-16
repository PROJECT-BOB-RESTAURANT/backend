package com.bob.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateReservationRequest {
    @NotNull
    private UUID tableObjectId;

    @NotBlank
    @Size(max = 120)
    private String guestName;

    @NotNull
    @Positive
    private Integer partySize;

    @NotNull
    private Instant startAt;

    @NotNull
    private Instant endAt;

    private String note;

    @AssertTrue(message = "endAt must be after startAt")
    public boolean isReservationIntervalValid() {
        if (startAt == null || endAt == null) {
            return true;
        }
        return endAt.isAfter(startAt);
    }
}


