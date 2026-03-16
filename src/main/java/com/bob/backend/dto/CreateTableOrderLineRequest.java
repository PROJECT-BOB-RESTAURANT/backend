package com.bob.backend.dto;

import com.bob.backend.model.TableOrderLineStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTableOrderLineRequest {
    @NotNull
    private UUID tableOrderId;

    @NotBlank
    @Size(max = 120)
    private String itemName;

    @NotNull
    @Positive
    private Integer quantity;

    @NotNull
    @DecimalMin("0.00")
    private BigDecimal unitPrice;

    private String note;
    private UUID placedByWorkerId;

    @Size(max = 120)
    private String placedByWorkerNameSnapshot;

    private TableOrderLineStatus status;
}

