package com.bob.backend.repository;

import com.bob.backend.entity.OpeningHourEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OpeningHourRepository extends JpaRepository<OpeningHourEntity, UUID> {
    List<OpeningHourEntity> findByRestaurantIdOrderByDayOfWeekAsc(UUID restaurantId);

    Optional<OpeningHourEntity> findByRestaurantIdAndDayOfWeek(UUID restaurantId, short dayOfWeek);

    void deleteByRestaurantId(UUID restaurantId);
}

