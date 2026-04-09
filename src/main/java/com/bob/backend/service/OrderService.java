package com.bob.backend.service;

import com.bob.backend.dto.*;
import com.bob.backend.entity.TableOrderEntity;
import com.bob.backend.entity.TableOrderLineEntity;
import com.bob.backend.exception.custom.ConflictException;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.OrderMapper;
import com.bob.backend.model.TableOrderLineStatus;
import com.bob.backend.model.TableOrderStatus;
import com.bob.backend.repository.FloorObjectRepository;
import com.bob.backend.repository.TableOrderLineRepository;
import com.bob.backend.repository.TableOrderRepository;
import com.bob.backend.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final TableOrderRepository tableOrderRepository;
    private final TableOrderLineRepository tableOrderLineRepository;
    private final FloorObjectRepository floorObjectRepository;
    private final WorkerRepository workerRepository;
    private final OrderMapper orderMapper;

    public List<TableOrderResponse> findByTable(UUID tableObjectId) {
        return tableOrderRepository.findByTableObjectIdOrderByCreatedAtDesc(tableObjectId)
                .stream().map(orderMapper::toOrderResponse).toList();
    }

    public List<TableOrderResponse> findOpenByTable(UUID tableObjectId) {
        return tableOrderRepository.findOpenOrdersByTable(tableObjectId)
                .stream().map(orderMapper::toOrderResponse).toList();
    }

    public TableOrderResponse findOrderById(UUID tableObjectId, UUID orderId) {
        return orderMapper.toOrderResponse(getOrderOrThrow(tableObjectId, orderId));
    }

    @Transactional
    public TableOrderResponse createOrder(UUID tableObjectId, CreateTableOrderRequest req) {
        var tableObject = floorObjectRepository.findById(tableObjectId)
                .orElseThrow(() -> new NotFoundException("Table object not found: " + tableObjectId));

        if (!FloorObjectService.TABLE_TYPES.contains(tableObject.getType())) {
            throw new ConflictException("Object type '" + tableObject.getType() + "' cannot have orders");
        }

        TableOrderEntity entity = new TableOrderEntity();
        entity.setTableObject(tableObject);
        if (req.workerId() != null) {
            entity.setWorker(workerRepository.findById(req.workerId())
                    .orElseThrow(() -> new NotFoundException("Worker not found: " + req.workerId())));
        }
        if (req.status() != null) entity.setStatus(req.status());
        return orderMapper.toOrderResponse(tableOrderRepository.save(entity));
    }

    @Transactional
    public TableOrderResponse updateOrder(UUID tableObjectId, UUID orderId, UpdateTableOrderRequest req) {
        TableOrderEntity entity = getOrderOrThrow(tableObjectId, orderId);
        if (req.workerId() != null) {
            entity.setWorker(workerRepository.findById(req.workerId())
                    .orElseThrow(() -> new NotFoundException("Worker not found: " + req.workerId())));
        }
        if (req.status() != null) {
            entity.setStatus(req.status());
            if (req.status() != TableOrderStatus.OPEN && entity.getClosedAt() == null) {
                entity.setClosedAt(Instant.now());
            }
        }
        if (req.closedAt() != null) entity.setClosedAt(req.closedAt());
        return orderMapper.toOrderResponse(tableOrderRepository.save(entity));
    }

    @Transactional
    public void deleteOrder(UUID tableObjectId, UUID orderId) {
        getOrderOrThrow(tableObjectId, orderId);
        tableOrderRepository.deleteById(orderId);
    }


    public List<TableOrderLineResponse> findLines(UUID orderId) {
        return tableOrderLineRepository.findByTableOrderIdOrderByCreatedAtAsc(orderId)
                .stream().map(orderMapper::toLineResponse).toList();
    }

    public TableOrderLineResponse findLineById(UUID orderId, UUID lineId) {
        return orderMapper.toLineResponse(getLineOrThrow(orderId, lineId));
    }

    public List<KitchenOrderLineResponse> findKitchenQueue(UUID restaurantId, boolean includeServed) {
        return tableOrderLineRepository.findKitchenQueueByRestaurantId(restaurantId, includeServed)
                .stream()
                .map(orderMapper::toKitchenLineResponse)
                .toList();
    }

    public BigDecimal computeTotal(UUID orderId) {
        return tableOrderLineRepository.computeOrderTotal(orderId);
    }

    @Transactional
    public TableOrderLineResponse addLine(UUID tableObjectId, UUID orderId, CreateTableOrderLineRequest req) {
        TableOrderEntity order = getOrderOrThrow(tableObjectId, orderId);
        Instant now = Instant.now();

        TableOrderLineEntity entity = new TableOrderLineEntity();
        entity.setTableOrder(order);
        entity.setItemName(req.itemName());
        entity.setQuantity(req.quantity());
        entity.setUnitPrice(req.unitPrice());
        entity.setNote(req.note());
        if (req.placedByWorkerId() != null) {
            entity.setPlacedByWorker(workerRepository.findById(req.placedByWorkerId())
                    .orElseThrow(() -> new NotFoundException("Worker not found: " + req.placedByWorkerId())));
        }
        entity.setPlacedByWorkerNameSnapshot(req.placedByWorkerNameSnapshot());
        entity.setStatusUpdatedAt(now);
        applyLineStatus(entity, req.status() != null ? req.status() : TableOrderLineStatus.PENDING, now);
        return orderMapper.toLineResponse(tableOrderLineRepository.save(entity));
    }

    @Transactional
    public TableOrderLineResponse updateLine(UUID tableObjectId, UUID orderId, UUID lineId,
                                             UpdateTableOrderLineRequest req) {
        getOrderOrThrow(tableObjectId, orderId);
        TableOrderLineEntity entity = getLineOrThrow(orderId, lineId);
        Instant now = Instant.now();
        if (req.itemName() != null) entity.setItemName(req.itemName());
        if (req.quantity() != null) entity.setQuantity(req.quantity());
        if (req.unitPrice() != null) entity.setUnitPrice(req.unitPrice());
        if (req.note() != null) entity.setNote(req.note());
        if (req.placedByWorkerId() != null) {
            entity.setPlacedByWorker(workerRepository.findById(req.placedByWorkerId())
                    .orElseThrow(() -> new NotFoundException("Worker not found: " + req.placedByWorkerId())));
        }
        if (req.placedByWorkerNameSnapshot() != null)
            entity.setPlacedByWorkerNameSnapshot(req.placedByWorkerNameSnapshot());
        if (req.status() != null) {
            applyLineStatus(entity, req.status(), now);
        }
        return orderMapper.toLineResponse(tableOrderLineRepository.save(entity));
    }

    @Transactional
    public void deleteLine(UUID tableObjectId, UUID orderId, UUID lineId) {
        getOrderOrThrow(tableObjectId, orderId);
        getLineOrThrow(orderId, lineId);
        tableOrderLineRepository.deleteById(lineId);
    }


    private TableOrderEntity getOrderOrThrow(UUID tableObjectId, UUID orderId) {
        return tableOrderRepository.findByIdAndTableObjectId(orderId, tableObjectId)
                .orElseThrow(() -> new NotFoundException("Order not found: " + orderId));
    }

    private TableOrderLineEntity getLineOrThrow(UUID orderId, UUID lineId) {
        return tableOrderLineRepository.findByIdAndTableOrderId(lineId, orderId)
                .orElseThrow(() -> new NotFoundException("Order line not found: " + lineId));
    }

    private void applyLineStatus(TableOrderLineEntity entity, TableOrderLineStatus status, Instant changedAt) {
        entity.setStatus(status);
        entity.setStatusUpdatedAt(changedAt);

        if (status == TableOrderLineStatus.IN_PROGRESS && entity.getInProgressAt() == null) {
            entity.setInProgressAt(changedAt);
        }
        if (status == TableOrderLineStatus.IN_PREP && entity.getInPrepAt() == null) {
            entity.setInPrepAt(changedAt);
        }
        if (status == TableOrderLineStatus.READY_FOR_SERVER && entity.getReadyForServerAt() == null) {
            entity.setReadyForServerAt(changedAt);
        }
        if (status == TableOrderLineStatus.SERVED && entity.getServedAt() == null) {
            entity.setServedAt(changedAt);
        }
    }

}
