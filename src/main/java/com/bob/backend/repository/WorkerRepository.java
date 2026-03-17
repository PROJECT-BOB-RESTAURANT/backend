package com.bob.backend.repository;

import com.bob.backend.entity.WorkerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WorkerRepository extends JpaRepository<WorkerEntity, UUID> {
    List<WorkerEntity> findByRestaurantIdOrderByNameAsc(UUID restaurantId);

    Optional<WorkerEntity> findByIdAndRestaurantId(UUID workerId, UUID restaurantId);

    boolean existsByIdAndRestaurantId(UUID workerId, UUID restaurantId);
}

