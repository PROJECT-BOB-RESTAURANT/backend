package com.bob.backend.controller;

import com.bob.backend.dto.CreateMenuFolderRequest;
import com.bob.backend.dto.MenuFolderResponse;
import com.bob.backend.dto.UpdateMenuFolderRequest;
import com.bob.backend.exception.api.ApiEnvelope;
import com.bob.backend.service.MenuFolderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{restaurantId}/menu-folders")
@RequiredArgsConstructor
@Validated
public class MenuFolderController {

    private final MenuFolderService menuFolderService;

    @GetMapping
    public ResponseEntity<ApiEnvelope<List<MenuFolderResponse>>> listMenuFolders(
            @PathVariable UUID restaurantId,
            @RequestParam(name = "parentId", required = false) UUID parentId
    ) {
        List<MenuFolderResponse> folders;
        if (parentId == null) {
            folders = menuFolderService.findRootFolders(restaurantId);
        } else {
            folders = menuFolderService.findChildren(restaurantId, parentId);
        }
        return ResponseEntity.ok(ApiEnvelope.of(folders));
    }

    @GetMapping("/{folderId}")
    public ResponseEntity<ApiEnvelope<MenuFolderResponse>> getMenuFolder(
            @PathVariable UUID restaurantId,
            @PathVariable UUID folderId
    ) {
        MenuFolderResponse folder = menuFolderService.findById(restaurantId, folderId);
        return ResponseEntity.ok(ApiEnvelope.of(folder));
    }

    @PostMapping
    public ResponseEntity<ApiEnvelope<MenuFolderResponse>> createMenuFolder(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody CreateMenuFolderRequest request
    ) {
        request.setRestaurantId(restaurantId);
        MenuFolderResponse created = menuFolderService.create(request);
        URI location = URI.create("/api/v1/restaurants/" + restaurantId + "/menu-folders/" + created.getId());
        return ResponseEntity.created(location).body(ApiEnvelope.of(created));
    }

    @PatchMapping("/{folderId}")
    public ResponseEntity<ApiEnvelope<MenuFolderResponse>> updateMenuFolder(
            @PathVariable UUID restaurantId,
            @PathVariable UUID folderId,
            @Valid @RequestBody UpdateMenuFolderRequest request
    ) {
        MenuFolderResponse updated = menuFolderService.update(restaurantId, folderId, request);
        return ResponseEntity.ok(ApiEnvelope.of(updated));
    }

    @DeleteMapping("/{folderId}")
    public ResponseEntity<Void> deleteMenuFolder(
            @PathVariable UUID restaurantId,
            @PathVariable UUID folderId
    ) {
        menuFolderService.delete(restaurantId, folderId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/tree")
    public ResponseEntity<ApiEnvelope<List<MenuFolderResponse>>> getMenuFolderTree(
            @PathVariable UUID restaurantId
    ) {
        List<MenuFolderResponse> tree = menuFolderService.getTree(restaurantId);
        return ResponseEntity.ok(ApiEnvelope.of(tree));
    }
}

