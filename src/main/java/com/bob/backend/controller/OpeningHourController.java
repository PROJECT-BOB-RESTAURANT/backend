package com.bob.backend.controller;

import com.bob.backend.dto.CreateOpeningHourOverrideRequest;
import com.bob.backend.dto.CreateOpeningHourRequest;
import com.bob.backend.dto.OpeningHourOverrideResponse;
import com.bob.backend.dto.OpeningHourResponse;
import com.bob.backend.dto.UpdateOpeningHourRequest;
import com.bob.backend.exception.api.ApiEnvelope;
import com.bob.backend.service.OpeningHourService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{restaurantId}/opening-hours")
@RequiredArgsConstructor
@Validated
public class OpeningHourController {

    private final OpeningHourService openingHourService;

    @GetMapping
    public ResponseEntity<ApiEnvelope<List<OpeningHourResponse>>> listOpeningHours(
            @PathVariable UUID restaurantId
    ) {
        List<OpeningHourResponse> hours = openingHourService.findByRestaurant(restaurantId);
        return ResponseEntity.ok(ApiEnvelope.of(hours));
    }

    @GetMapping("/{dayOfWeek}")
    public ResponseEntity<ApiEnvelope<OpeningHourResponse>> getOpeningHour(
            @PathVariable UUID restaurantId,
            @PathVariable short dayOfWeek
    ) {
        OpeningHourResponse hour = openingHourService.findByRestaurantAndDay(restaurantId, dayOfWeek);
        return ResponseEntity.ok(ApiEnvelope.of(hour));
    }

    @PutMapping("/{dayOfWeek}")
    public ResponseEntity<ApiEnvelope<OpeningHourResponse>> upsertOpeningHour(
            @PathVariable UUID restaurantId,
            @PathVariable short dayOfWeek,
            @Valid @RequestBody CreateOpeningHourRequest request
    ) {
        CreateOpeningHourRequest scopedRequest = new CreateOpeningHourRequest(
                dayOfWeek,
                request.openTime(),
                request.closeTime(),
                request.closed()
        );
        OpeningHourResponse updated = openingHourService.upsert(restaurantId, scopedRequest);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiEnvelope<OpeningHourResponse>> updateOpeningHour(
            @PathVariable UUID restaurantId,
            @PathVariable UUID id,
            @Valid @RequestBody UpdateOpeningHourRequest request
    ) {
        OpeningHourResponse updated = openingHourService.update(id, request);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @PutMapping
    public ResponseEntity<ApiEnvelope<List<OpeningHourResponse>>> upsertWeeklyOpeningHours(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody List<CreateOpeningHourRequest> requests
    ) {
        List<OpeningHourResponse> updated = openingHourService.bulkUpsertWeekly(restaurantId, requests);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @GetMapping("/overrides")
    public ResponseEntity<ApiEnvelope<List<OpeningHourOverrideResponse>>> listOpeningHourOverrides(
            @PathVariable UUID restaurantId
    ) {
        List<OpeningHourOverrideResponse> overrides = openingHourService.findOverridesByRestaurant(restaurantId);
        return ResponseEntity.ok(ApiEnvelope.of(overrides));
    }

    @PutMapping("/overrides/{serviceDate}")
    public ResponseEntity<ApiEnvelope<OpeningHourOverrideResponse>> upsertOpeningHourOverride(
            @PathVariable UUID restaurantId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate serviceDate,
            @Valid @RequestBody CreateOpeningHourOverrideRequest request
    ) {
        CreateOpeningHourOverrideRequest scopedRequest = new CreateOpeningHourOverrideRequest(
                serviceDate,
                request.openTime(),
                request.closeTime(),
                request.closed()
        );

        OpeningHourOverrideResponse updated = openingHourService.upsertOverride(restaurantId, serviceDate, scopedRequest);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @DeleteMapping("/overrides/{serviceDate}")
    public ResponseEntity<Void> deleteOpeningHourOverride(
            @PathVariable UUID restaurantId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate serviceDate
    ) {
        openingHourService.deleteOverride(restaurantId, serviceDate);
        return ResponseEntity.noContent().build();
    }
}
