package com.bob.backend.service;

import com.bob.backend.dto.CreateMenuFolderRequest;
import com.bob.backend.dto.MenuFolderResponse;
import com.bob.backend.dto.UpdateMenuFolderRequest;
import com.bob.backend.entity.MenuFolderEntity;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.MenuFolderMapper;
import com.bob.backend.repository.MenuFolderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MenuFolderService {

    private final MenuFolderRepository menuFolderRepository;
    private final RestaurantService restaurantService;
    private final MenuFolderMapper menuFolderMapper;

    public List<MenuFolderResponse> findByRestaurant(UUID restaurantId) {
        return menuFolderRepository.findByRestaurantIdOrderBySortOrderAscNameAsc(restaurantId)
                .stream().map(menuFolderMapper::toResponse).toList();
    }

    public List<MenuFolderResponse> findRootFolders(UUID restaurantId) {
        return menuFolderRepository.findByRestaurantIdAndParentFolderIsNullOrderBySortOrderAscNameAsc(restaurantId)
                .stream().map(menuFolderMapper::toResponse).toList();
    }

    public List<MenuFolderResponse> findChildren(UUID restaurantId, UUID parentFolderId) {
        return menuFolderRepository.findByRestaurantIdAndParentFolderIdOrderBySortOrderAscNameAsc(restaurantId, parentFolderId)
                .stream().map(menuFolderMapper::toResponse).toList();
    }

    public MenuFolderResponse findById(UUID restaurantId, UUID folderId) {
        return menuFolderMapper.toResponse(getOrThrow(restaurantId, folderId));
    }

    @Transactional
    public MenuFolderResponse create(UUID restaurantId, CreateMenuFolderRequest req) {
        var restaurant = restaurantService.getOrThrow(restaurantId);
        MenuFolderEntity parent = null;
        if (req.parentFolderId() != null) {
            parent = getOrThrow(restaurantId, req.parentFolderId());
        }
        MenuFolderEntity entity = new MenuFolderEntity();
        entity.setRestaurant(restaurant);
        entity.setParentFolder(parent);
        entity.setName(req.name());
        entity.setSortOrder(req.sortOrder() != null ? req.sortOrder() : 0);
        return menuFolderMapper.toResponse(menuFolderRepository.save(entity));
    }

    @Transactional
    public MenuFolderResponse update(UUID restaurantId, UUID folderId, UpdateMenuFolderRequest req) {
        MenuFolderEntity entity = getOrThrow(restaurantId, folderId);
        if (req.parentFolderId() != null) {
            entity.setParentFolder(getOrThrow(restaurantId, req.parentFolderId()));
        }
        if (req.name() != null) entity.setName(req.name());
        if (req.sortOrder() != null) entity.setSortOrder(req.sortOrder());
        return menuFolderMapper.toResponse(menuFolderRepository.save(entity));
    }

    @Transactional
    public void delete(UUID restaurantId, UUID folderId) {
        getOrThrow(restaurantId, folderId);
        menuFolderRepository.deleteById(folderId);
    }

    MenuFolderEntity getOrThrow(UUID restaurantId, UUID folderId) {
        return menuFolderRepository.findByIdAndRestaurantId(folderId, restaurantId)
                .orElseThrow(() -> new NotFoundException("Menu folder not found: " + folderId));
    }

    public List<MenuFolderResponse> getTree(UUID restaurantId) {
        return findByRestaurant(restaurantId);
    }

}
