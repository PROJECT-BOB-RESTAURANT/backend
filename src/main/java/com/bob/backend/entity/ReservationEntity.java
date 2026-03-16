package com.bob.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reservation", indexes = {
        @Index(name = "idx_reservation_table", columnList = "table_object_id"),
        @Index(name = "idx_reservation_time", columnList = "start_at, end_at")

})
public class ReservationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "table_object_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private FloorObjectEntity tableObject;

    @NotBlank(message = "Guest name must not be empty")
    @Column(name = "guest_name", length = 120, nullable = false)
    private String guestName;

    @NotNull
    @Positive(message = "Party size must be positive")
    @Column(name = "party_size", nullable = false)
    private Integer partySize;

    @NotNull
    @Column(name = "start_at", nullable = false)
    private Instant openTime;

    @NotNull
    @Column(name = "end_at", nullable = false)
    private Instant endTime;

    @Column(columnDefinition = "TEXT")
    private String note;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Instant createdAt;
}
