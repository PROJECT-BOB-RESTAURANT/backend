package com.bob.backend.controller;

import com.bob.backend.dto.*;
import com.bob.backend.exception.api.ApiEnvelope;
import com.bob.backend.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{restaurantId}")
@RequiredArgsConstructor
@Validated
public class TableOrderController {

    private final OrderService orderService;

    @GetMapping("/tables/{tableObjectId}/orders")
    public ResponseEntity<ApiEnvelope<List<TableOrderResponse>>> listOrders(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId
    ) {
        List<TableOrderResponse> orders = orderService.findByTable(tableObjectId);
        return ResponseEntity.ok(ApiEnvelope.of(orders));
    }

    @GetMapping("/tables/{tableObjectId}/orders/open")
    public ResponseEntity<ApiEnvelope<List<TableOrderResponse>>> listOpenOrders(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId
    ) {
        List<TableOrderResponse> orders = orderService.findOpenByTable(tableObjectId);
        return ResponseEntity.ok(ApiEnvelope.of(orders));
    }

    @GetMapping("/tables/{tableObjectId}/orders/{orderId}")
    public ResponseEntity<ApiEnvelope<TableOrderResponse>> getOrder(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @PathVariable UUID orderId
    ) {
        TableOrderResponse order = orderService.findOrderById(tableObjectId, orderId);
        return ResponseEntity.ok(ApiEnvelope.of(order));
    }

    @PostMapping("/tables/{tableObjectId}/orders")
    public ResponseEntity<ApiEnvelope<TableOrderResponse>> createOrder(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @Valid @RequestBody CreateTableOrderRequest request
    ) {
        TableOrderResponse created = orderService.createOrder(tableObjectId, request);
        URI location = URI.create("/api/v1/restaurants/" + restaurantId + "/tables/" + tableObjectId + "/orders/" + created.id());
        return ResponseEntity.status(HttpStatus.CREATED).location(location).body(ApiEnvelope.of(created));
    }

    @PatchMapping("/tables/{tableObjectId}/orders/{orderId}")
    public ResponseEntity<ApiEnvelope<TableOrderResponse>> updateOrder(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @PathVariable UUID orderId,
            @Valid @RequestBody UpdateTableOrderRequest request
    ) {
        TableOrderResponse updated = orderService.updateOrder(tableObjectId, orderId, request);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @DeleteMapping("/tables/{tableObjectId}/orders/{orderId}")
    public ResponseEntity<Void> deleteOrder(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @PathVariable UUID orderId
    ) {
        orderService.deleteOrder(tableObjectId, orderId);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/tables/{tableObjectId}/orders/{orderId}/lines")
    public ResponseEntity<ApiEnvelope<List<TableOrderLineResponse>>> listOrderLines(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @PathVariable UUID orderId
    ) {
        List<TableOrderLineResponse> lines = orderService.findLines(orderId);
        return ResponseEntity.ok(ApiEnvelope.of(lines));
    }

    @GetMapping("/tables/{tableObjectId}/orders/{orderId}/lines/{lineId}")
    public ResponseEntity<ApiEnvelope<TableOrderLineResponse>> getOrderLine(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @PathVariable UUID orderId,
            @PathVariable UUID lineId
    ) {
        TableOrderLineResponse line = orderService.findLineById(orderId, lineId);
        return ResponseEntity.ok(ApiEnvelope.of(line));
    }

    @GetMapping("/kitchen/order-lines")
    public ResponseEntity<ApiEnvelope<List<KitchenOrderLineResponse>>> listKitchenOrderLines(
            @PathVariable UUID restaurantId,
            @RequestParam(defaultValue = "false") boolean includeServed
    ) {
        List<KitchenOrderLineResponse> lines = orderService.findKitchenQueue(restaurantId, includeServed);
        return ResponseEntity.ok(ApiEnvelope.of(lines));
    }

    @GetMapping("/tables/{tableObjectId}/orders/{orderId}/total")
    public ResponseEntity<ApiEnvelope<BigDecimal>> getOrderTotal(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @PathVariable UUID orderId
    ) {
        BigDecimal total = orderService.computeTotal(orderId);
        return ResponseEntity.ok(ApiEnvelope.of(total));
    }

    @PostMapping("/tables/{tableObjectId}/orders/{orderId}/lines")
    public ResponseEntity<ApiEnvelope<TableOrderLineResponse>> addOrderLine(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @PathVariable UUID orderId,
            @Valid @RequestBody CreateTableOrderLineRequest request
    ) {
        TableOrderLineResponse created = orderService.addLine(tableObjectId, orderId, request);
        URI location = URI.create("/api/v1/restaurants/" + restaurantId + "/tables/" + tableObjectId
                + "/orders/" + orderId + "/lines/" + created.id());
        return ResponseEntity.status(HttpStatus.CREATED).location(location).body(ApiEnvelope.of(created));
    }

    @PatchMapping("/tables/{tableObjectId}/orders/{orderId}/lines/{lineId}")
    public ResponseEntity<ApiEnvelope<TableOrderLineResponse>> updateOrderLine(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @PathVariable UUID orderId,
            @PathVariable UUID lineId,
            @Valid @RequestBody UpdateTableOrderLineRequest request
    ) {
        TableOrderLineResponse updated = orderService.updateLine(tableObjectId, orderId, lineId, request);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @DeleteMapping("/tables/{tableObjectId}/orders/{orderId}/lines/{lineId}")
    public ResponseEntity<Void> deleteOrderLine(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @PathVariable UUID orderId,
            @PathVariable UUID lineId
    ) {
        orderService.deleteLine(tableObjectId, orderId, lineId);
        return ResponseEntity.noContent().build();
    }
}
