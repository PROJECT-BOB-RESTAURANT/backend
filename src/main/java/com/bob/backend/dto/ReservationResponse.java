package com.bob.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponse {
    private UUID id;
    private UUID tableObjectId;
    private String guestName;
    private int partySize;
    private Instant startAt;
    private Instant endAt;
    private String note;
    private Instant createdAt;
}

