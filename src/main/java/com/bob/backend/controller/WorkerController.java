package com.bob.backend.controller;

import com.bob.backend.dto.CreateWorkerRequest;
import com.bob.backend.dto.UpdateWorkerRequest;
import com.bob.backend.dto.WorkerResponse;
import com.bob.backend.exception.api.ApiEnvelope;
import com.bob.backend.service.WorkerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{restaurantId}/workers")
@RequiredArgsConstructor
@Validated
public class WorkerController {

    private final WorkerService workerService;

    @GetMapping
    public ResponseEntity<ApiEnvelope<List<WorkerResponse>>> listWorkers(@PathVariable UUID restaurantId) {
        List<WorkerResponse> workers = workerService.findByRestaurant(restaurantId);
        return ResponseEntity.ok(ApiEnvelope.of(workers));
    }

    @GetMapping("/{workerId}")
    public ResponseEntity<ApiEnvelope<WorkerResponse>> getWorker(
            @PathVariable UUID restaurantId,
            @PathVariable UUID workerId
    ) {
        WorkerResponse worker = workerService.findById(restaurantId, workerId);
        return ResponseEntity.ok(ApiEnvelope.of(worker));
    }

    @PostMapping
    public ResponseEntity<ApiEnvelope<WorkerResponse>> createWorker(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody CreateWorkerRequest request
    ) {
        request.setRestaurantId(restaurantId);
        WorkerResponse created = workerService.create(request);
        URI location = URI.create("/api/v1/restaurants/" + restaurantId + "/workers/" + created.getId());
        return ResponseEntity.created(location).body(ApiEnvelope.of(created));
    }

    @PatchMapping("/{workerId}")
    public ResponseEntity<ApiEnvelope<WorkerResponse>> updateWorker(
            @PathVariable UUID restaurantId,
            @PathVariable UUID workerId,
            @Valid @RequestBody UpdateWorkerRequest request
    ) {
        WorkerResponse updated = workerService.update(restaurantId, workerId, request);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @DeleteMapping("/{workerId}")
    public ResponseEntity<Void> deleteWorker(
            @PathVariable UUID restaurantId,
            @PathVariable UUID workerId
    ) {
        workerService.delete(restaurantId, workerId);
        return ResponseEntity.noContent().build();
    }
}

