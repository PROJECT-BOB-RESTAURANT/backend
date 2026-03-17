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
public class FloorResponse {
    private UUID id;
    private UUID restaurantId;
    private String name;
    private Integer width;
    private Integer height;
    private BigDecimal canvasZoom;
    private int canvasPosX;
    private int canvasPosY;
    private Instant createdAt;
    private Instant updatedAt;
}

