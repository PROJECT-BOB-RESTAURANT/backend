package com.bob.backend.service;

import com.bob.backend.dto.CreateReservationRequest;
import com.bob.backend.dto.ReservationResponse;
import com.bob.backend.dto.UpdateReservationRequest;
import com.bob.backend.entity.ReservationEntity;
import com.bob.backend.exception.custom.ConflictException;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.repository.FloorObjectRepository;
import com.bob.backend.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final FloorObjectRepository floorObjectRepository;

    public List<ReservationResponse> findByRestaurantAndFilters(UUID restaurantId, LocalDate day, UUID floorId, UUID tableObjectId) {
        Instant from = null;
        Instant to = null;
        if (day != null) {
            from = day.atStartOfDay().toInstant(ZoneOffset.UTC);
            to = day.plusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC);
        }
        return reservationRepository.findByRestaurantAndFilters(restaurantId, from, to, floorId, tableObjectId)
                .stream().map(this::toResponse).toList();
    }

    public List<ReservationResponse> findByTable(UUID tableObjectId) {
        return reservationRepository.findByTableObjectIdOrderByStartAtAsc(tableObjectId)
                .stream().map(this::toResponse).toList();
    }

    public List<ReservationResponse> findWindow(UUID tableObjectId, Instant from, Instant to) {
        return reservationRepository.findOverlappingWindow(tableObjectId, from, to)
                .stream().map(this::toResponse).toList();
    }

    public ReservationResponse getReservationStatus(UUID tableObjectId, Instant at) {
        Instant target = at != null ? at : Instant.now();
        return reservationRepository.findCurrentForTable(tableObjectId, target)
                .map(this::toResponse)
                .orElse(null);
    }

    public ReservationResponse findById(UUID id) {
        return toResponse(getOrThrow(id));
    }

    @Transactional
    public ReservationResponse create(CreateReservationRequest req) {
        var tableObject = floorObjectRepository.findForUpdate(req.getTableObjectId())
                .orElseThrow(() -> new NotFoundException("Table object not found: " + req.getTableObjectId()));

        if (!FloorObjectService.TABLE_TYPES.contains(tableObject.getType())) {
            throw new ConflictException("Object type '" + tableObject.getType() + "' is not reservable");
        }

        if (reservationRepository.existsConflict(
                req.getTableObjectId(), req.getStartAt(), req.getEndAt(), null)) {
            throw new ConflictException("Reservation overlaps with an existing booking");
        }

        ReservationEntity entity = new ReservationEntity();
        entity.setTableObject(tableObject);
        entity.setGuestName(req.getGuestName());
        entity.setPartySize(req.getPartySize());
        entity.setStartAt(req.getStartAt());
        entity.setEndAt(req.getEndAt());
        entity.setNote(req.getNote());
        return toResponse(reservationRepository.save(entity));
    }

    @Transactional
    public ReservationResponse update(UUID id, UpdateReservationRequest req) {
        ReservationEntity entity = getOrThrow(id);

        Instant from = req.getStartAt() != null ? req.getStartAt() : entity.getStartAt();
        Instant to   = req.getEndAt()   != null ? req.getEndAt()   : entity.getEndAt();

        if (reservationRepository.existsConflict(entity.getTableObject().getId(), from, to, id)) {
            throw new ConflictException("Updated time window overlaps with an existing booking");
        }

        if (req.getGuestName() != null) entity.setGuestName(req.getGuestName());
        if (req.getPartySize() != null) entity.setPartySize(req.getPartySize());
        if (req.getStartAt() != null) entity.setStartAt(req.getStartAt());
        if (req.getEndAt() != null) entity.setEndAt(req.getEndAt());
        if (req.getNote() != null) entity.setNote(req.getNote());
        return toResponse(reservationRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        getOrThrow(id);
        reservationRepository.deleteById(id);
    }

    private ReservationEntity getOrThrow(UUID id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reservation not found: " + id));
    }

    private ReservationResponse toResponse(ReservationEntity e) {
        return new ReservationResponse(
                e.getId(),
                e.getTableObject().getId(),
                e.getGuestName(),
                e.getPartySize(),
                e.getStartAt(),
                e.getEndAt(),
                e.getNote(),
                e.getCreatedAt()
        );
    }
}

