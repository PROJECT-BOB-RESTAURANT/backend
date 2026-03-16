package com.bob.backend.dto;

import com.bob.backend.model.TableOrderLineStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TableOrderLineResponse {
    private UUID id;
    private UUID tableOrderId;
    private String itemName;
    private int quantity;
    private BigDecimal unitPrice;
    private String note;
    private UUID placedByWorkerId;
    private String placedByWorkerNameSnapshot;
    private TableOrderLineStatus status;
    private Instant createdAt;
}

