package com.bob.backend.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalTime;

public record CreateOpeningHourRequest(
        @Min(1)
        @Max(7)
        Short dayOfWeek,
        @NotNull
        LocalTime openTime,
        @NotNull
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
