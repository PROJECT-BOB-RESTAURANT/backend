package com.bob.backend.repository;

import com.bob.backend.entity.RestaurantEntity;
import com.bob.backend.entity.WorkerEntity;
import com.bob.backend.model.WorkerRole;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WorkerRepository extends JpaRepository<WorkerEntity, UUID> {
    List<WorkerEntity> findByRestaurantIdOrderByNameAsc(UUID restaurantId);

    Optional<WorkerEntity> findByIdAndRestaurantId(UUID workerId, UUID restaurantId);

    boolean existsByIdAndRestaurantId(UUID workerId, UUID restaurantId);

    boolean existsByRestaurantIdAndUserIdAndRole(UUID restaurantId, UUID userId, WorkerRole role);

    @Query("""
            select distinct w.restaurant
            from WorkerEntity w
            where w.user.id = :userId and w.role = :role
            order by w.restaurant.name asc
            """)
    List<RestaurantEntity> findDistinctRestaurantsByUserIdAndRoleOrderByRestaurantNameAsc(UUID userId, WorkerRole role);
}

