package com.bob.backend.service;

import com.bob.backend.dto.CreateMenuItemRequest;
import com.bob.backend.dto.MenuItemResponse;
import com.bob.backend.dto.UpdateMenuItemRequest;
import com.bob.backend.entity.MenuItemEntity;
import com.bob.backend.exception.NotFoundException;
import com.bob.backend.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final MenuFolderService menuFolderService;

    public List<MenuItemResponse> findByFolder(UUID restaurantId, UUID folderId) {
        menuFolderService.getOrThrow(restaurantId, folderId); // scope check
        return menuItemRepository.findByFolderIdOrderBySortOrderAscNameAsc(folderId)
                .stream().map(this::toResponse).toList();
    }

    public List<MenuItemResponse> findAllByRestaurant(UUID restaurantId) {
        return menuItemRepository.findAllByRestaurantId(restaurantId)
                .stream().map(this::toResponse).toList();
    }

    public MenuItemResponse findById(UUID restaurantId, UUID folderId, UUID itemId) {
        menuFolderService.getOrThrow(restaurantId, folderId); // scope check
        return toResponse(getOrThrow(folderId, itemId));
    }

    @Transactional
    public MenuItemResponse create(UUID restaurantId, CreateMenuItemRequest req) {
        var folder = menuFolderService.getOrThrow(restaurantId, req.getFolderId());
        MenuItemEntity entity = new MenuItemEntity();
        entity.setFolder(folder);
        entity.setName(req.getName());
        entity.setPrice(req.getPrice());
        entity.setSortOrder(req.getSortOrder() != null ? req.getSortOrder() : 0);
        return toResponse(menuItemRepository.save(entity));
    }

    @Transactional
    public MenuItemResponse update(UUID restaurantId, UUID folderId, UUID itemId, UpdateMenuItemRequest req) {
        menuFolderService.getOrThrow(restaurantId, folderId); // scope check
        MenuItemEntity entity = getOrThrow(folderId, itemId);
        if (req.getName() != null) entity.setName(req.getName());
        if (req.getPrice() != null) entity.setPrice(req.getPrice());
        if (req.getSortOrder() != null) entity.setSortOrder(req.getSortOrder());
        return toResponse(menuItemRepository.save(entity));
    }

    @Transactional
    public void delete(UUID restaurantId, UUID folderId, UUID itemId) {
        menuFolderService.getOrThrow(restaurantId, folderId); // scope check
        getOrThrow(folderId, itemId);
        menuItemRepository.deleteById(itemId);
    }

    private MenuItemEntity getOrThrow(UUID folderId, UUID itemId) {
        return menuItemRepository.findByIdAndFolderId(itemId, folderId)
                .orElseThrow(() -> new NotFoundException("Menu item not found: " + itemId));
    }

    private MenuItemResponse toResponse(MenuItemEntity e) {
        return new MenuItemResponse(
                e.getId(),
                e.getFolder().getId(),
                e.getName(),
                e.getPrice(),
                e.getSortOrder(),
                e.getCreatedAt()
        );
    }
}

