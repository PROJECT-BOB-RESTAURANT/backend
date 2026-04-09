package com.bob.backend.entity;

import com.bob.backend.model.TableOrderLineStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "table_order_line", indexes = {
        @Index(name = "idx_table_order_line_order", columnList = "table_order_id"),
        @Index(name = "idx_table_order_line_status_created", columnList = "status, created_at")

})
public class TableOrderLineEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "table_order_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private TableOrderEntity tableOrder;

    @Column(name = "item_name", length = 120, nullable = false)
    private String itemName;

    @Column(nullable = false)
    private int quantity;

    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(columnDefinition = "TEXT")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "placed_by_worker_id")
    private WorkerEntity placedByWorker;

    @Column(name = "placed_by_worker_name_snapshot", length = 120)
    private String placedByWorkerNameSnapshot;

    @Enumerated(EnumType.STRING)
    @Column(length = 30, nullable = false)
    private TableOrderLineStatus status = TableOrderLineStatus.PENDING;

    @Column(name = "status_updated_at", nullable = false)
    private Instant statusUpdatedAt;

    @Column(name = "in_progress_at")
    private Instant inProgressAt;

    @Column(name = "in_prep_at")
    private Instant inPrepAt;

    @Column(name = "ready_for_server_at")
    private Instant readyForServerAt;

    @Column(name = "served_at")
    private Instant servedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Instant createdAt;
}
