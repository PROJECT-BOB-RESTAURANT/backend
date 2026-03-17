package com.bob.backend.repository;

import com.bob.backend.entity.FloorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FloorRepository extends JpaRepository<FloorEntity, UUID> {
    List<FloorEntity> findByRestaurantIdOrderByNameAsc(UUID restaurantId);

    Optional<FloorEntity> findByIdAndRestaurantId(UUID floorId, UUID restaurantId);

    long countByRestaurantId(UUID restaurantId);
}

