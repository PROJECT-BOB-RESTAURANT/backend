package com.bob.backend.repository;

import com.bob.backend.entity.MenuFolderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MenuFolderRepository extends JpaRepository<MenuFolderEntity, UUID> {
    List<MenuFolderEntity> findByRestaurantIdOrderBySortOrderAscNameAsc(UUID restaurantId);

    List<MenuFolderEntity> findByRestaurantIdAndParentFolderIdOrderBySortOrderAscNameAsc(
            UUID restaurantId,
            UUID parentFolderId
    );

    List<MenuFolderEntity> findByRestaurantIdAndParentFolderIsNullOrderBySortOrderAscNameAsc(UUID restaurantId);

    Optional<MenuFolderEntity> findByIdAndRestaurantId(UUID folderId, UUID restaurantId);
}

