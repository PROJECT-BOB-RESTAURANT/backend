package com.bob.backend.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.time.LocalTime;

public record UpdateOpeningHourRequest(
        @Min(1)
        @Max(7)
        Short dayOfWeek,
        LocalTime openTime,
        LocalTime closeTime,
        Boolean closed
) {

    @AssertTrue(message = "closeTime must differ from openTime when day is open")
    public boolean isOpenCloseWhenOpenValid() {
        if (Boolean.TRUE.equals(closed)) {
            return true;
        }
        if (openTime == null || closeTime == null) {
            return true;
        }
        return !closeTime.equals(openTime);
    }
}
