package com.bob.backend.dto;

import com.bob.backend.model.TableOrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TableOrderResponse {
    private UUID id;
    private UUID tableObjectId;
    private UUID workerId;
    private TableOrderStatus status;
    private Instant createdAt;
    private Instant closedAt;
}

