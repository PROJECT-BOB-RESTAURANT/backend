package com.bob.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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
@Table(name = "floor_object", indexes = {
        @Index(name = "idx_floor_object_floor", columnList = "floor_id"),
        @Index(name = "idx_floor_object_type", columnList = "type")
})
public class FloorObjectEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "floor_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private FloorEntity floor;

    @NotBlank(message = "Floor object type must not be empty")
    @Column(length = 50, nullable = false)
    private String type;

    @NotNull
    @Column(nullable = false)
    private Integer x;

    @NotNull
    @Column(nullable = false)
    private Integer y;

    @Positive(message = "Width must be positive")
    @Column(nullable = true)
    private Integer width;

    @Positive(message = "Height must be positive")
    @Column(nullable = true)
    private Integer height;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal rotation = BigDecimal.valueOf(0.00);

    @Column(name = "scale_x", nullable = false, precision = 6, scale = 3)
    private BigDecimal scaleX = BigDecimal.valueOf(1.00);

    @Column(name = "scale_y", nullable = false, precision = 6, scale = 3)
    private BigDecimal scaleY = BigDecimal.valueOf(1.00);

    @NotNull
    @Column(columnDefinition = "jsonb", nullable = false)
    private String metadata = "{}";

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
    private Instant updatedAt;
}
