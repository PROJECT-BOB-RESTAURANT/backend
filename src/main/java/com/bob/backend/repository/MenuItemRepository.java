package com.bob.backend.repository;

import com.bob.backend.entity.MenuItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MenuItemRepository extends JpaRepository<MenuItemEntity, UUID> {
    List<MenuItemEntity> findByFolderIdOrderBySortOrderAscNameAsc(UUID folderId);

    Optional<MenuItemEntity> findByIdAndFolderId(UUID itemId, UUID folderId);

    @Query("""
        select i from MenuItemEntity i
        join i.folder f
        where f.restaurant.id = :restaurantId
        order by f.sortOrder, i.sortOrder, i.name
        """)
    List<MenuItemEntity> findAllByRestaurantId(@Param("restaurantId") UUID restaurantId);
}

