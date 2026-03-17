package com.bob.backend.repository;

import com.bob.backend.entity.RestaurantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RestaurantRepository extends JpaRepository<RestaurantEntity, UUID> {
    List<RestaurantEntity> findAllByOrderByNameAsc();

    boolean existsByNameIgnoreCase(String name);
}

