package com.bob.backend.service;

import com.bob.backend.dto.CreateTableOrderLineRequest;
import com.bob.backend.dto.CreateTableOrderRequest;
import com.bob.backend.dto.TableOrderLineResponse;
import com.bob.backend.dto.TableOrderResponse;
import com.bob.backend.dto.UpdateTableOrderLineRequest;
import com.bob.backend.dto.UpdateTableOrderRequest;
import com.bob.backend.entity.TableOrderEntity;
import com.bob.backend.entity.TableOrderLineEntity;
import com.bob.backend.exception.ConflictException;
import com.bob.backend.exception.NotFoundException;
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

    // ── Order header ──────────────────────────────────────────────────────────

    public List<TableOrderResponse> findByTable(UUID tableObjectId) {
        return tableOrderRepository.findByTableObjectIdOrderByCreatedAtDesc(tableObjectId)
                .stream().map(this::toOrderResponse).toList();
    }

    public List<TableOrderResponse> findOpenByTable(UUID tableObjectId) {
        return tableOrderRepository.findOpenOrdersByTable(tableObjectId)
                .stream().map(this::toOrderResponse).toList();
    }

    public TableOrderResponse findOrderById(UUID tableObjectId, UUID orderId) {
        return toOrderResponse(getOrderOrThrow(tableObjectId, orderId));
    }

    @Transactional
    public TableOrderResponse createOrder(CreateTableOrderRequest req) {
        var tableObject = floorObjectRepository.findById(req.getTableObjectId())
                .orElseThrow(() -> new NotFoundException("Table object not found: " + req.getTableObjectId()));

        if (!FloorObjectService.TABLE_TYPES.contains(tableObject.getType())) {
            throw new ConflictException("Object type '" + tableObject.getType() + "' cannot have orders");
        }

        TableOrderEntity entity = new TableOrderEntity();
        entity.setTableObject(tableObject);
        if (req.getWorkerId() != null) {
            entity.setWorker(workerRepository.findById(req.getWorkerId())
                    .orElseThrow(() -> new NotFoundException("Worker not found: " + req.getWorkerId())));
        }
        if (req.getStatus() != null) entity.setStatus(req.getStatus());
        return toOrderResponse(tableOrderRepository.save(entity));
    }

    @Transactional
    public TableOrderResponse updateOrder(UUID tableObjectId, UUID orderId, UpdateTableOrderRequest req) {
        TableOrderEntity entity = getOrderOrThrow(tableObjectId, orderId);
        if (req.getWorkerId() != null) {
            entity.setWorker(workerRepository.findById(req.getWorkerId())
                    .orElseThrow(() -> new NotFoundException("Worker not found: " + req.getWorkerId())));
        }
        if (req.getStatus() != null) {
            entity.setStatus(req.getStatus());
            if (req.getStatus() != TableOrderStatus.OPEN && entity.getClosedAt() == null) {
                entity.setClosedAt(Instant.now());
            }
        }
        if (req.getClosedAt() != null) entity.setClosedAt(req.getClosedAt());
        return toOrderResponse(tableOrderRepository.save(entity));
    }

    @Transactional
    public void deleteOrder(UUID tableObjectId, UUID orderId) {
        getOrderOrThrow(tableObjectId, orderId);
        tableOrderRepository.deleteById(orderId);
    }

    // ── Order lines ───────────────────────────────────────────────────────────

    public List<TableOrderLineResponse> findLines(UUID orderId) {
        return tableOrderLineRepository.findByTableOrderIdOrderByCreatedAtAsc(orderId)
                .stream().map(this::toLineResponse).toList();
    }

    public TableOrderLineResponse findLineById(UUID orderId, UUID lineId) {
        return toLineResponse(getLineOrThrow(orderId, lineId));
    }

    public BigDecimal computeTotal(UUID orderId) {
        return tableOrderLineRepository.computeOrderTotal(orderId);
    }

    @Transactional
    public TableOrderLineResponse addLine(UUID tableObjectId, UUID orderId, CreateTableOrderLineRequest req) {
        TableOrderEntity order = getOrderOrThrow(tableObjectId, orderId);

        TableOrderLineEntity entity = new TableOrderLineEntity();
        entity.setTableOrder(order);
        entity.setItemName(req.getItemName());
        entity.setQuantity(req.getQuantity());
        entity.setUnitPrice(req.getUnitPrice());
        entity.setNote(req.getNote());
        if (req.getPlacedByWorkerId() != null) {
            entity.setPlacedByWorker(workerRepository.findById(req.getPlacedByWorkerId())
                    .orElseThrow(() -> new NotFoundException("Worker not found: " + req.getPlacedByWorkerId())));
        }
        entity.setPlacedByWorkerNameSnapshot(req.getPlacedByWorkerNameSnapshot());
        if (req.getStatus() != null) entity.setStatus(req.getStatus());
        return toLineResponse(tableOrderLineRepository.save(entity));
    }

    @Transactional
    public TableOrderLineResponse updateLine(UUID tableObjectId, UUID orderId, UUID lineId,
                                             UpdateTableOrderLineRequest req) {
        getOrderOrThrow(tableObjectId, orderId); // scope check
        TableOrderLineEntity entity = getLineOrThrow(orderId, lineId);
        if (req.getItemName() != null) entity.setItemName(req.getItemName());
        if (req.getQuantity() != null) entity.setQuantity(req.getQuantity());
        if (req.getUnitPrice() != null) entity.setUnitPrice(req.getUnitPrice());
        if (req.getNote() != null) entity.setNote(req.getNote());
        if (req.getPlacedByWorkerId() != null) {
            entity.setPlacedByWorker(workerRepository.findById(req.getPlacedByWorkerId())
                    .orElseThrow(() -> new NotFoundException("Worker not found: " + req.getPlacedByWorkerId())));
        }
        if (req.getPlacedByWorkerNameSnapshot() != null)
            entity.setPlacedByWorkerNameSnapshot(req.getPlacedByWorkerNameSnapshot());
        if (req.getStatus() != null) entity.setStatus(req.getStatus());
        return toLineResponse(tableOrderLineRepository.save(entity));
    }

    @Transactional
    public void deleteLine(UUID tableObjectId, UUID orderId, UUID lineId) {
        getOrderOrThrow(tableObjectId, orderId); // scope check
        getLineOrThrow(orderId, lineId);
        tableOrderLineRepository.deleteById(lineId);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private TableOrderEntity getOrderOrThrow(UUID tableObjectId, UUID orderId) {
        return tableOrderRepository.findByIdAndTableObjectId(orderId, tableObjectId)
                .orElseThrow(() -> new NotFoundException("Order not found: " + orderId));
    }

    private TableOrderLineEntity getLineOrThrow(UUID orderId, UUID lineId) {
        return tableOrderLineRepository.findByIdAndTableOrderId(lineId, orderId)
                .orElseThrow(() -> new NotFoundException("Order line not found: " + lineId));
    }

    private TableOrderResponse toOrderResponse(TableOrderEntity e) {
        return new TableOrderResponse(
                e.getId(),
                e.getTableObject().getId(),
                e.getWorker() != null ? e.getWorker().getId() : null,
                e.getStatus(),
                e.getCreatedAt(),
                e.getClosedAt()
        );
    }

    private TableOrderLineResponse toLineResponse(TableOrderLineEntity e) {
        return new TableOrderLineResponse(
                e.getId(),
                e.getTableOrder().getId(),
                e.getItemName(),
                e.getQuantity(),
                e.getUnitPrice(),
                e.getNote(),
                e.getPlacedByWorker() != null ? e.getPlacedByWorker().getId() : null,
                e.getPlacedByWorkerNameSnapshot(),
                e.getStatus(),
                e.getCreatedAt()
        );
    }
}


