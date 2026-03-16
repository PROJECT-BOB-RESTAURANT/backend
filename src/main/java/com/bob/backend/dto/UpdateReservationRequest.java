package com.bob.backend.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateReservationRequest {
    @Pattern(regexp = ".*\\S.*")
    @Size(max = 120)
    private String guestName;

    @Positive
    private Integer partySize;

    private Instant startAt;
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



