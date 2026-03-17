package com.bob.backend.controller;

import com.bob.backend.dto.CreateFloorRequest;
import com.bob.backend.dto.FloorResponse;
import com.bob.backend.dto.UpdateFloorRequest;
import com.bob.backend.exception.api.ApiEnvelope;
import com.bob.backend.service.FloorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{restaurantId}/floors")
@RequiredArgsConstructor
@Validated
public class FloorController {

    private final FloorService floorService;

    @GetMapping
    public ResponseEntity<ApiEnvelope<List<FloorResponse>>> listFloors(@PathVariable UUID restaurantId) {
        List<FloorResponse> floors = floorService.findByRestaurant(restaurantId);
        return ResponseEntity.ok(ApiEnvelope.of(floors));
    }

    @GetMapping("/{floorId}")
    public ResponseEntity<ApiEnvelope<FloorResponse>> getFloor(
            @PathVariable UUID restaurantId,
            @PathVariable UUID floorId
    ) {
        FloorResponse floor = floorService.findById(restaurantId, floorId);
        return ResponseEntity.ok(ApiEnvelope.of(floor));
    }

    @PostMapping
    public ResponseEntity<ApiEnvelope<FloorResponse>> createFloor(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody CreateFloorRequest request
    ) {
        request.setRestaurantId(restaurantId);
        FloorResponse created = floorService.create(request);
        URI location = URI.create("/api/v1/restaurants/" + restaurantId + "/floors/" + created.getId());
        return ResponseEntity.created(location).body(ApiEnvelope.of(created));
    }

    @PatchMapping("/{floorId}")
    public ResponseEntity<ApiEnvelope<FloorResponse>> updateFloor(
            @PathVariable UUID restaurantId,
            @PathVariable UUID floorId,
            @Valid @RequestBody UpdateFloorRequest request
    ) {
        FloorResponse updated = floorService.update(restaurantId, floorId, request);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @DeleteMapping("/{floorId}")
    public ResponseEntity<Void> deleteFloor(
            @PathVariable UUID restaurantId,
            @PathVariable UUID floorId
    ) {
        floorService.delete(restaurantId, floorId);
        return ResponseEntity.noContent().build();
    }
}

