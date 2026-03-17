package com.bob.backend.repository;

import com.bob.backend.entity.TableOrderEntity;
import com.bob.backend.model.TableOrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TableOrderRepository extends JpaRepository<TableOrderEntity, UUID> {
    List<TableOrderEntity> findByTableObjectIdOrderByCreatedAtDesc(UUID tableObjectId);

    @Query("""
        select o from TableOrderEntity o
        where o.tableObject.id = :tableObjectId
          and o.status = com.bob.backend.model.TableOrderStatus.OPEN
        order by o.createdAt desc
        """)
    List<TableOrderEntity> findOpenOrdersByTable(@Param("tableObjectId") UUID tableObjectId);

    List<TableOrderEntity> findByTableObjectIdAndStatusOrderByCreatedAtDesc(UUID tableObjectId, TableOrderStatus status);

    Optional<TableOrderEntity> findByIdAndTableObjectId(UUID orderId, UUID tableObjectId);
}


