package com.bob.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FloorObjectResponse {
    private UUID id;
    private UUID floorId;
    private String type;
    private int x;
    private int y;
    private int width;
    private int height;
    private BigDecimal rotation;
    private BigDecimal scaleX;
    private BigDecimal scaleY;
    private String metadata;
    private Instant createdAt;
    private Instant updatedAt;
}


