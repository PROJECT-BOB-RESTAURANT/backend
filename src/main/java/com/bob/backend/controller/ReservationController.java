package com.bob.backend.controller;

import com.bob.backend.dto.CreateReservationRequest;
import com.bob.backend.dto.ReservationResponse;
import com.bob.backend.dto.UpdateReservationRequest;
import com.bob.backend.exception.api.ApiEnvelope;
import com.bob.backend.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{restaurantId}")
@RequiredArgsConstructor
@Validated
public class ReservationController {

    private final ReservationService reservationService;

    @GetMapping("/reservations")
    public ResponseEntity<ApiEnvelope<List<ReservationResponse>>> listReservations(
            @PathVariable UUID restaurantId,
            @RequestParam(name = "day", required = false) LocalDate day,
            @RequestParam(name = "floorId", required = false) UUID floorId,
            @RequestParam(name = "tableObjectId", required = false) UUID tableObjectId
    ) {
        List<ReservationResponse> reservations = reservationService.findByRestaurantAndFilters(
                restaurantId, day, floorId, tableObjectId
        );
        return ResponseEntity.ok(ApiEnvelope.of(reservations));
    }

    @GetMapping("/tables/{tableObjectId}/reservations")
    public ResponseEntity<ApiEnvelope<List<ReservationResponse>>> listReservationsForTable(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId
    ) {
        List<ReservationResponse> reservations = reservationService.findByTable(tableObjectId);
        return ResponseEntity.ok(ApiEnvelope.of(reservations));
    }

    @GetMapping("/tables/{tableObjectId}/reservations/window")
    public ResponseEntity<ApiEnvelope<List<ReservationResponse>>> listReservationsWindow(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @RequestParam("from") Instant from,
            @RequestParam("to") Instant to
    ) {
        List<ReservationResponse> reservations = reservationService.findWindow(tableObjectId, from, to);
        return ResponseEntity.ok(ApiEnvelope.of(reservations));
    }

    @GetMapping("/tables/{tableObjectId}/reservation-status")
    public ResponseEntity<ApiEnvelope<ReservationResponse>> getTableReservationStatus(
            @PathVariable UUID restaurantId,
            @PathVariable UUID tableObjectId,
            @RequestParam(name = "at", required = false) Instant at
    ) {
        ReservationResponse status = reservationService.getReservationStatus(tableObjectId, at);
        return ResponseEntity.ok(ApiEnvelope.of(status));
    }

    @GetMapping("/reservations/{reservationId}")
    public ResponseEntity<ApiEnvelope<ReservationResponse>> getReservation(
            @PathVariable UUID restaurantId,
            @PathVariable UUID reservationId
    ) {
        ReservationResponse reservation = reservationService.findById(reservationId);
        return ResponseEntity.ok(ApiEnvelope.of(reservation));
    }

    @PostMapping("/reservations")
    public ResponseEntity<ApiEnvelope<ReservationResponse>> createReservation(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody CreateReservationRequest request
    ) {
        ReservationResponse created = reservationService.create(request);
        URI location = URI.create("/api/v1/restaurants/" + restaurantId + "/reservations/" + created.getId());
        return ResponseEntity.status(HttpStatus.CREATED).location(location).body(ApiEnvelope.of(created));
    }

    @PatchMapping("/reservations/{reservationId}")
    public ResponseEntity<ApiEnvelope<ReservationResponse>> updateReservation(
            @PathVariable UUID restaurantId,
            @PathVariable UUID reservationId,
            @Valid @RequestBody UpdateReservationRequest request
    ) {
        ReservationResponse updated = reservationService.update(reservationId, request);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @DeleteMapping("/reservations/{reservationId}")
    public ResponseEntity<Void> deleteReservation(
            @PathVariable UUID restaurantId,
            @PathVariable UUID reservationId
    ) {
        reservationService.delete(reservationId);
        return ResponseEntity.noContent().build();
    }
}
