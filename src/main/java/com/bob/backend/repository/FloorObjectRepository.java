package com.bob.backend.repository;

import com.bob.backend.entity.FloorObjectEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FloorObjectRepository extends JpaRepository<FloorObjectEntity, UUID> {
    List<FloorObjectEntity> findByFloorId(UUID floorId);

    @Query("""
        select o from FloorObjectEntity o
        where o.floor.id = :floorId
          and o.type in :tableTypes
        order by o.id
        """)
    List<FloorObjectEntity> findTableObjectsByFloorId(
            @Param("floorId") UUID floorId,
            @Param("tableTypes") Collection<String> tableTypes
    );

    Optional<FloorObjectEntity> findByIdAndFloorId(UUID objectId, UUID floorId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select o from FloorObjectEntity o where o.id = :id")
    Optional<FloorObjectEntity> findForUpdate(@Param("id") UUID id);
}

