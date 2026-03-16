package com.bob.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "floor", indexes = {
        @Index(name = "idx_floor_restaurant", columnList = "restaurant_id")
})
public class FloorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "restaurant_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private RestaurantEntity restaurant;

    @NotBlank(message = "Floor name must not be empty")
    @Column(length = 120, nullable = false)
    private String name;

    @Positive(message = "Width must be positive")
    @Column(nullable = true)
    private Integer width;

    @Positive(message = "Height must be positive")
    @Column(nullable = true)
    private Integer height;

    @DecimalMin(value = "0.40", message = "Zoom must be >= 0.40")
    @DecimalMax(value = "2.50", message = "Zoom must be <= 2.50")
    @Column(name = "canvas_zoom", nullable = false, precision = 5, scale = 2)
    private BigDecimal canvasZoom = BigDecimal.valueOf(1.00);

    @Column(name = "canvas_pos_x", nullable = false)
    private Integer canvasPosX = 160;

    @Column(name = "canvas_pos_y",nullable = false)
    private Integer canvasPosY = 90;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
    private Instant updatedAt;
}
