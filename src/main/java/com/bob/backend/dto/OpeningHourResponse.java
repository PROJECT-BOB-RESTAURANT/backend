package com.bob.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OpeningHourResponse {
    private UUID id;
    private UUID restaurantId;
    private short dayOfWeek;
    private LocalTime openTime;
    private LocalTime closeTime;
    private boolean closed;
}

