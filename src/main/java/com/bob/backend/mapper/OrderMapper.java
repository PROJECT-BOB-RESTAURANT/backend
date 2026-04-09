package com.bob.backend.mapper;

import com.bob.backend.dto.TableOrderLineResponse;
import com.bob.backend.dto.TableOrderResponse;
import com.bob.backend.dto.KitchenOrderLineResponse;
import com.bob.backend.entity.TableOrderEntity;
import com.bob.backend.entity.TableOrderLineEntity;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public TableOrderResponse toOrderResponse(TableOrderEntity entity) {
        return new TableOrderResponse(
                entity.getId(),
                entity.getTableObject().getId(),
                entity.getWorker() != null ? entity.getWorker().getId() : null,
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getClosedAt()
        );
    }

    public TableOrderLineResponse toLineResponse(TableOrderLineEntity entity) {
        return new TableOrderLineResponse(
                entity.getId(),
                entity.getTableOrder().getId(),
                entity.getTableOrder().getTableObject().getId(),
                entity.getItemName(),
                entity.getQuantity(),
                entity.getUnitPrice(),
                entity.getNote(),
                entity.getPlacedByWorker() != null ? entity.getPlacedByWorker().getId() : null,
                entity.getPlacedByWorkerNameSnapshot(),
                entity.getStatus(),
                entity.getStatusUpdatedAt(),
                entity.getInProgressAt(),
                entity.getInPrepAt(),
                entity.getReadyForServerAt(),
                entity.getServedAt(),
                entity.getCreatedAt()
        );
    }

    public KitchenOrderLineResponse toKitchenLineResponse(TableOrderLineEntity entity) {
        return new KitchenOrderLineResponse(
                entity.getId(),
                entity.getTableOrder().getId(),
                entity.getTableOrder().getTableObject().getId(),
                entity.getTableOrder().getTableObject().getFloor().getId(),
                entity.getTableOrder().getTableObject().getFloor().getName(),
                entity.getItemName(),
                entity.getQuantity(),
                entity.getUnitPrice(),
                entity.getNote(),
                entity.getPlacedByWorker() != null ? entity.getPlacedByWorker().getId() : null,
                entity.getPlacedByWorkerNameSnapshot(),
                entity.getStatus(),
                entity.getStatusUpdatedAt(),
                entity.getInProgressAt(),
                entity.getInPrepAt(),
                entity.getReadyForServerAt(),
                entity.getServedAt(),
                entity.getCreatedAt()
        );
    }
}
