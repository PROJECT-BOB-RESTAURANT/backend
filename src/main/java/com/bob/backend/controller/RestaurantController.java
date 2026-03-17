package com.bob.backend.controller;

import com.bob.backend.dto.CreateRestaurantRequest;
import com.bob.backend.dto.RestaurantResponse;
import com.bob.backend.dto.UpdateRestaurantRequest;
import com.bob.backend.exception.api.ApiEnvelope;
import com.bob.backend.service.RestaurantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants")
@RequiredArgsConstructor
@Validated
public class RestaurantController {

    private final RestaurantService restaurantService;

    @GetMapping
    public ResponseEntity<ApiEnvelope<List<RestaurantResponse>>> listRestaurants() {
        List<RestaurantResponse> restaurants = restaurantService.findAll();
        return ResponseEntity.ok(ApiEnvelope.of(restaurants));
    }

    @GetMapping("/{restaurantId}")
    public ResponseEntity<ApiEnvelope<RestaurantResponse>> getRestaurant(@PathVariable UUID restaurantId) {
        RestaurantResponse restaurant = restaurantService.findById(restaurantId);
        return ResponseEntity.ok(ApiEnvelope.of(restaurant));
    }

    @PostMapping
    public ResponseEntity<ApiEnvelope<RestaurantResponse>> createRestaurant(
            @Valid @RequestBody CreateRestaurantRequest request
    ) {
        RestaurantResponse created = restaurantService.create(request);
        URI location = URI.create("/api/v1/restaurants/" + created.getId());
        return ResponseEntity.created(location).body(ApiEnvelope.of(created));
    }

    @PatchMapping("/{restaurantId}")
    public ResponseEntity<ApiEnvelope<RestaurantResponse>> updateRestaurant(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody UpdateRestaurantRequest request
    ) {
        RestaurantResponse updated = restaurantService.update(restaurantId, request);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @DeleteMapping("/{restaurantId}")
    public ResponseEntity<Void> deleteRestaurant(@PathVariable UUID restaurantId) {
        restaurantService.delete(restaurantId);
        return ResponseEntity.noContent().build();
    }
}

