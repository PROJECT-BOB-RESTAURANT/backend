package com.bob.backend.dto;

import com.bob.backend.model.TableOrderLineStatus;
import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.DecimalMin;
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
public class UpdateTableOrderLineRequest {
    @NullOrNotBlank
    @Size(max = 120)
    private String itemName;

    @Positive
    private Integer quantity;

    @DecimalMin("0.00")
    private BigDecimal unitPrice;

    private String note;
    private UUID placedByWorkerId;

    @Size(max = 120)
    private String placedByWorkerNameSnapshot;

    private TableOrderLineStatus status;
}
