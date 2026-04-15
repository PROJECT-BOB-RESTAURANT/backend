package com.bob.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "opening_hour_override", uniqueConstraints = {
        @UniqueConstraint(name = "uq_opening_hour_override_restaurant_date", columnNames = {"restaurant_id", "service_date"})
}, indexes = {
        @Index(name = "idx_opening_hour_override_restaurant", columnList = "restaurant_id"),
        @Index(name = "idx_opening_hour_override_service_date", columnList = "service_date")
})
public class OpeningHourOverrideEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "restaurant_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private RestaurantEntity restaurant;

    @Column(name = "service_date", nullable = false)
    private LocalDate serviceDate;

    @Column(name = "open_time", nullable = false)
    private LocalTime openTime;

    @Column(name = "close_time", nullable = false)
    private LocalTime closeTime;

    @Column(name = "is_closed", nullable = false)
    private boolean closed = false;
}
