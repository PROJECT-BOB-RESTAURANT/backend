package com.bob.backend.controller;

import com.bob.backend.dto.CreateMenuItemRequest;
import com.bob.backend.dto.MenuItemResponse;
import com.bob.backend.dto.UpdateMenuItemRequest;
import com.bob.backend.exception.api.ApiEnvelope;
import com.bob.backend.service.MenuItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{restaurantId}")
@RequiredArgsConstructor
@Validated
public class MenuItemController {

    private final MenuItemService menuItemService;

    @GetMapping("/menu-items")
    public ResponseEntity<ApiEnvelope<List<MenuItemResponse>>> listMenuItemsByFolder(
            @PathVariable UUID restaurantId,
            @RequestParam("folderId") UUID folderId
    ) {
        List<MenuItemResponse> items = menuItemService.findByFolder(restaurantId, folderId);
        return ResponseEntity.ok(ApiEnvelope.of(items));
    }

    @GetMapping("/menu-items/all")
    public ResponseEntity<ApiEnvelope<List<MenuItemResponse>>> listAllMenuItems(
            @PathVariable UUID restaurantId
    ) {
        List<MenuItemResponse> items = menuItemService.findAllByRestaurant(restaurantId);
        return ResponseEntity.ok(ApiEnvelope.of(items));
    }

    @GetMapping("/menu-folders/{folderId}/menu-items/{itemId}")
    public ResponseEntity<ApiEnvelope<MenuItemResponse>> getMenuItem(
            @PathVariable UUID restaurantId,
            @PathVariable UUID folderId,
            @PathVariable UUID itemId
    ) {
        MenuItemResponse item = menuItemService.findById(restaurantId, folderId, itemId);
        return ResponseEntity.ok(ApiEnvelope.of(item));
    }

    @PostMapping("/menu-items")
    public ResponseEntity<ApiEnvelope<MenuItemResponse>> createMenuItem(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody CreateMenuItemRequest request
    ) {
        MenuItemResponse created = menuItemService.create(restaurantId, request);
        URI location = URI.create("/api/v1/restaurants/" + restaurantId + "/menu-folders/" + created.getFolderId() + "/menu-items/" + created.getId());
        return ResponseEntity.created(location).body(ApiEnvelope.of(created));
    }

    @PatchMapping("/menu-folders/{folderId}/menu-items/{itemId}")
    public ResponseEntity<ApiEnvelope<MenuItemResponse>> updateMenuItem(
            @PathVariable UUID restaurantId,
            @PathVariable UUID folderId,
            @PathVariable UUID itemId,
            @Valid @RequestBody UpdateMenuItemRequest request
    ) {
        MenuItemResponse updated = menuItemService.update(restaurantId, folderId, itemId, request);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @DeleteMapping("/menu-folders/{folderId}/menu-items/{itemId}")
    public ResponseEntity<Void> deleteMenuItem(
            @PathVariable UUID restaurantId,
            @PathVariable UUID folderId,
            @PathVariable UUID itemId
    ) {
        menuItemService.delete(restaurantId, folderId, itemId);
        return ResponseEntity.noContent().build();
    }
}

