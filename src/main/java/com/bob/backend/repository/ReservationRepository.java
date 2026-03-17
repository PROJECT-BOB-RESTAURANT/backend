package com.bob.backend.repository;

import com.bob.backend.entity.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface ReservationRepository extends JpaRepository<ReservationEntity, UUID> {
    List<ReservationEntity> findByTableObjectIdOrderByStartAtAsc(UUID tableObjectId);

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

    @Query("""
        select r from ReservationEntity r
        where r.tableObject.floor.restaurant.id = :restaurantId
          and (:from is null or r.endAt > :from)
          and (:to   is null or r.startAt < :to)
          and (:floorId is null or r.tableObject.floor.id = :floorId)
          and (:tableObjectId is null or r.tableObject.id = :tableObjectId)
        order by r.startAt asc
        """)
    List<ReservationEntity> findByRestaurantAndFilters(
            @Param("restaurantId") UUID restaurantId,
            @Param("from") Instant from,
            @Param("to") Instant to,
            @Param("floorId") UUID floorId,
            @Param("tableObjectId") UUID tableObjectId
    );

    @Query("""
        select r from ReservationEntity r
        where r.tableObject.id = :tableObjectId
          and r.startAt <= :at and r.endAt > :at
        order by r.startAt asc
        """)
    java.util.Optional<ReservationEntity> findCurrentForTable(
            @Param("tableObjectId") UUID tableObjectId,
            @Param("at") Instant at
    );
}

