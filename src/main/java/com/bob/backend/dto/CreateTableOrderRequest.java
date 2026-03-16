package com.bob.backend.dto;

import com.bob.backend.model.TableOrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTableOrderRequest {
    @NotNull
    private UUID tableObjectId;

    private UUID workerId;
    private TableOrderStatus status;
}

