package com.bob.backend.repository;

import com.bob.backend.entity.TableOrderLineEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TableOrderLineRepository extends JpaRepository<TableOrderLineEntity, UUID> {
    List<TableOrderLineEntity> findByTableOrderIdOrderByCreatedAtAsc(UUID tableOrderId);

    Optional<TableOrderLineEntity> findByIdAndTableOrderId(UUID lineId, UUID tableOrderId);

    @Query("""
        select coalesce(sum(l.unitPrice * l.quantity), 0)
        from TableOrderLineEntity l
        where l.tableOrder.id = :tableOrderId
          and l.status <> com.bob.backend.model.TableOrderLineStatus.VOID
        """)
    BigDecimal computeOrderTotal(@Param("tableOrderId") UUID tableOrderId);
}

