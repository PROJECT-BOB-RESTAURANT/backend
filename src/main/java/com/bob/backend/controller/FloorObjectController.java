package com.bob.backend.controller;

import com.bob.backend.dto.CreateFloorObjectRequest;
import com.bob.backend.dto.FloorObjectResponse;
import com.bob.backend.dto.UpdateFloorObjectRequest;
import com.bob.backend.exception.api.ApiEnvelope;
import com.bob.backend.service.FloorObjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{restaurantId}/floors/{floorId}/objects")
@RequiredArgsConstructor
@Validated
public class FloorObjectController {

    private final FloorObjectService floorObjectService;

    @GetMapping
    public ResponseEntity<ApiEnvelope<List<FloorObjectResponse>>> listFloorObjects(
            @PathVariable UUID restaurantId,
            @PathVariable UUID floorId
    ) {
        List<FloorObjectResponse> objects = floorObjectService.findByFloor(restaurantId, floorId);
        return ResponseEntity.ok(ApiEnvelope.of(objects));
    }

    @GetMapping("/{objectId}")
    public ResponseEntity<ApiEnvelope<FloorObjectResponse>> getFloorObject(
            @PathVariable UUID restaurantId,
            @PathVariable UUID floorId,
            @PathVariable UUID objectId
    ) {
        FloorObjectResponse object = floorObjectService.findById(restaurantId, floorId, objectId);
        return ResponseEntity.ok(ApiEnvelope.of(object));
    }

    @PostMapping
    public ResponseEntity<ApiEnvelope<FloorObjectResponse>> createFloorObject(
            @PathVariable UUID restaurantId,
            @PathVariable UUID floorId,
            @Valid @RequestBody CreateFloorObjectRequest request
    ) {
        request.setFloorId(floorId);
        FloorObjectResponse created = floorObjectService.create(restaurantId, request);
        URI location = URI.create("/api/v1/restaurants/" + restaurantId + "/floors/" + floorId + "/objects/" + created.getId());
        return ResponseEntity.created(location).body(ApiEnvelope.of(created));
    }

    @PatchMapping("/{objectId}")
    public ResponseEntity<ApiEnvelope<FloorObjectResponse>> updateFloorObject(
            @PathVariable UUID restaurantId,
            @PathVariable UUID floorId,
            @PathVariable UUID objectId,
            @Valid @RequestBody UpdateFloorObjectRequest request
    ) {
        FloorObjectResponse updated = floorObjectService.update(restaurantId, floorId, objectId, request);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @DeleteMapping("/{objectId}")
    public ResponseEntity<Void> deleteFloorObject(
            @PathVariable UUID restaurantId,
            @PathVariable UUID floorId,
            @PathVariable UUID objectId
    ) {
        floorObjectService.delete(restaurantId, floorId, objectId);
        return ResponseEntity.noContent().build();
    }

     @PutMapping(":bulk-upsert")
     public ResponseEntity<ApiEnvelope<List<FloorObjectResponse>>> bulkUpsertFloorObjects(
             @PathVariable UUID restaurantId,
             @PathVariable UUID floorId,
             @Valid @RequestBody List<CreateFloorObjectRequest> requests
     ) {
         List<FloorObjectResponse> updated = floorObjectService.bulkUpsert(restaurantId, floorId, requests);
         return ResponseEntity.ok(ApiEnvelope.of(updated));
     }
}

