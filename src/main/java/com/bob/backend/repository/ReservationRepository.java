package com.bob.backend.repository;

import com.bob.backend.entity.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface ReservationRepository extends JpaRepository<ReservationEntity, UUID> {
    List<ReservationEntity> findByTableObjectIdOrderByOpenTimeAsc(UUID tableObjectId);

    @Query("""
        select r from ReservationEntity r
        where r.tableObject.id = :tableObjectId
          and r.endAt > :from
          and r.startAt < :to
        order by r.startAt asc
        """)
    List<ReservationEntity> findOverlappingWindow(
            @Param("tableObjectId") UUID tableObjectId,
            @Param("from") Instant from,
            @Param("to") Instant to
    );

    @Query("""
        select count(r) > 0 from ReservationEntity r
        where r.tableObject.id = :tableObjectId
          and r.endAt > :from
          and r.startAt < :to
          and (:excludeId is null or r.id <> :excludeId)
        """)
    boolean existsConflict(
            @Param("tableObjectId") UUID tableObjectId,
            @Param("from") Instant from,
            @Param("to") Instant to,
            @Param("excludeId") UUID excludeId
    );
}

