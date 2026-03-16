package com.bob.backend.entity;

import com.bob.backend.model.TableOrderStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "table_order", indexes = {
        @Index(name = "idx_table_order_table", columnList = "table_object_id"),
        @Index(name = "idx_table_order_worker", columnList = "worker_id")

})
public class TableOrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "table_object_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private FloorObjectEntity tableObject;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private WorkerEntity worker;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(length = 30, nullable = false)
    private TableOrderStatus status = TableOrderStatus.OPEN;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Instant createdAt;

    @Column(name = "closed_at")
    private Instant closedAt;
}
