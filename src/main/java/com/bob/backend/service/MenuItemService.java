package com.bob.backend.service;

import com.bob.backend.dto.CreateMenuItemRequest;
import com.bob.backend.dto.MenuItemResponse;
import com.bob.backend.dto.UpdateMenuItemRequest;
import com.bob.backend.entity.MenuItemEntity;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.MenuItemMapper;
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
    private final MenuItemMapper menuItemMapper;

    public List<MenuItemResponse> findByFolder(UUID restaurantId, UUID folderId) {
        menuFolderService.getOrThrow(restaurantId, folderId);
        return menuItemRepository.findByFolderIdOrderBySortOrderAscNameAsc(folderId)
                .stream().map(menuItemMapper::toResponse).toList();
    }

    public List<MenuItemResponse> findAllByRestaurant(UUID restaurantId) {
        return menuItemRepository.findAllByRestaurantId(restaurantId)
                .stream().map(menuItemMapper::toResponse).toList();
    }

    public MenuItemResponse findById(UUID restaurantId, UUID folderId, UUID itemId) {
        menuFolderService.getOrThrow(restaurantId, folderId);
        return menuItemMapper.toResponse(getOrThrow(folderId, itemId));
    }

    @Transactional
    public MenuItemResponse create(UUID restaurantId, CreateMenuItemRequest req) {
        var folder = menuFolderService.getOrThrow(restaurantId, req.folderId());
        MenuItemEntity entity = new MenuItemEntity();
        entity.setFolder(folder);
        entity.setName(req.name());
        entity.setPrice(req.price());
        entity.setSortOrder(req.sortOrder() != null ? req.sortOrder() : 0);
        return menuItemMapper.toResponse(menuItemRepository.save(entity));
    }

    @Transactional
    public MenuItemResponse update(UUID restaurantId, UUID folderId, UUID itemId, UpdateMenuItemRequest req) {
        menuFolderService.getOrThrow(restaurantId, folderId);
        MenuItemEntity entity = getOrThrow(folderId, itemId);
        if (req.name() != null) entity.setName(req.name());
        if (req.price() != null) entity.setPrice(req.price());
        if (req.sortOrder() != null) entity.setSortOrder(req.sortOrder());
        return menuItemMapper.toResponse(menuItemRepository.save(entity));
    }

    @Transactional
    public void delete(UUID restaurantId, UUID folderId, UUID itemId) {
        menuFolderService.getOrThrow(restaurantId, folderId);
        getOrThrow(folderId, itemId);
        menuItemRepository.deleteById(itemId);
    }

    private MenuItemEntity getOrThrow(UUID folderId, UUID itemId) {
        return menuItemRepository.findByIdAndFolderId(itemId, folderId)
                .orElseThrow(() -> new NotFoundException("Menu item not found: " + itemId));
    }

}
