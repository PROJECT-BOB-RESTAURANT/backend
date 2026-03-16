package com.bob.backend.service;

import com.bob.backend.dto.CreateMenuFolderRequest;
import com.bob.backend.dto.MenuFolderResponse;
import com.bob.backend.dto.UpdateMenuFolderRequest;
import com.bob.backend.entity.MenuFolderEntity;
import com.bob.backend.exception.custom.NotFoundException;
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

    public List<MenuFolderResponse> findByRestaurant(UUID restaurantId) {
        return menuFolderRepository.findByRestaurantIdOrderBySortOrderAscNameAsc(restaurantId)
                .stream().map(this::toResponse).toList();
    }

    public List<MenuFolderResponse> findRootFolders(UUID restaurantId) {
        return menuFolderRepository.findByRestaurantIdAndParentFolderIsNullOrderBySortOrderAscNameAsc(restaurantId)
                .stream().map(this::toResponse).toList();
    }

    public List<MenuFolderResponse> findChildren(UUID restaurantId, UUID parentFolderId) {
        return menuFolderRepository.findByRestaurantIdAndParentFolderIdOrderBySortOrderAscNameAsc(restaurantId, parentFolderId)
                .stream().map(this::toResponse).toList();
    }

    public MenuFolderResponse findById(UUID restaurantId, UUID folderId) {
        return toResponse(getOrThrow(restaurantId, folderId));
    }

    @Transactional
    public MenuFolderResponse create(CreateMenuFolderRequest req) {
        var restaurant = restaurantService.getOrThrow(req.getRestaurantId());
        MenuFolderEntity parent = null;
        if (req.getParentFolderId() != null) {
            parent = getOrThrow(req.getRestaurantId(), req.getParentFolderId());
        }
        MenuFolderEntity entity = new MenuFolderEntity();
        entity.setRestaurant(restaurant);
        entity.setParentFolder(parent);
        entity.setName(req.getName());
        entity.setSortOrder(req.getSortOrder() != null ? req.getSortOrder() : 0);
        return toResponse(menuFolderRepository.save(entity));
    }

    @Transactional
    public MenuFolderResponse update(UUID restaurantId, UUID folderId, UpdateMenuFolderRequest req) {
        MenuFolderEntity entity = getOrThrow(restaurantId, folderId);
        if (req.getParentFolderId() != null) {
            entity.setParentFolder(getOrThrow(restaurantId, req.getParentFolderId()));
        }
        if (req.getName() != null) entity.setName(req.getName());
        if (req.getSortOrder() != null) entity.setSortOrder(req.getSortOrder());
        return toResponse(menuFolderRepository.save(entity));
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

    private MenuFolderResponse toResponse(MenuFolderEntity e) {
        return new MenuFolderResponse(
                e.getId(),
                e.getRestaurant().getId(),
                e.getParentFolder() != null ? e.getParentFolder().getId() : null,
                e.getName(),
                e.getSortOrder(),
                e.getCreatedAt()
        );
    }
}

