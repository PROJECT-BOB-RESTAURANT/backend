package com.bob.backend.repository;

import com.bob.backend.entity.OpeningHourOverrideEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OpeningHourOverrideRepository extends JpaRepository<OpeningHourOverrideEntity, UUID> {
    List<OpeningHourOverrideEntity> findByRestaurantIdOrderByServiceDateAsc(UUID restaurantId);

    Optional<OpeningHourOverrideEntity> findByRestaurantIdAndServiceDate(UUID restaurantId, LocalDate serviceDate);

    void deleteByRestaurantIdAndServiceDate(UUID restaurantId, LocalDate serviceDate);

    void deleteByRestaurantId(UUID restaurantId);
}
