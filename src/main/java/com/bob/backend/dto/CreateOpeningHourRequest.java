package com.bob.backend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.AssertTrue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOpeningHourRequest {
    @NotNull
    private UUID restaurantId;

    @Min(1)
    @Max(7)
    private Short dayOfWeek;

    @NotNull
    private LocalTime openTime;

    @NotNull
    private LocalTime closeTime;

    private Boolean closed;

    @AssertTrue(message = "closeTime must be after openTime when day is open")
    public boolean isOpenCloseWhenOpenValid() {
        if (Boolean.TRUE.equals(closed)) {
            return true;
        }
        if (openTime == null || closeTime == null) {
            return true;
        }
        return closeTime.isAfter(openTime);
    }
}


