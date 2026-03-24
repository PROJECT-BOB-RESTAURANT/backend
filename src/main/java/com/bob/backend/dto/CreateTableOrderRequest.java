package com.bob.backend.dto;

import com.bob.backend.model.TableOrderStatus;

import java.util.UUID;

public record CreateTableOrderRequest(
        UUID workerId,
        TableOrderStatus status
) {
}
