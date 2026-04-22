package com.bob.backend.service;

import com.bob.backend.dto.CreateReservationRequest;
import com.bob.backend.dto.ReservationResponse;
import com.bob.backend.dto.UpdateReservationRequest;
import com.bob.backend.entity.ReservationEntity;
import com.bob.backend.exception.custom.ConflictException;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.ReservationMapper;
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
    private final OpeningHourService openingHourService;
    private final ReservationMapper reservationMapper;

    public List<ReservationResponse> findByRestaurantAndFilters(UUID restaurantId, LocalDate day, UUID floorId, UUID tableObjectId) {
        Instant from = null;
        Instant to = null;
        if (day != null) {
            from = day.atStartOfDay().toInstant(ZoneOffset.UTC);
            to = day.plusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC);
        }
        return reservationRepository.findByRestaurantAndFilters(restaurantId, from, to, floorId, tableObjectId)
                .stream().map(reservationMapper::toResponse).toList();
    }

    public List<ReservationResponse> findByTable(UUID tableObjectId) {
        return reservationRepository.findByTableObjectIdOrderByStartAtAsc(tableObjectId)
                .stream().map(reservationMapper::toResponse).toList();
    }

    public List<ReservationResponse> findWindow(UUID tableObjectId, Instant from, Instant to) {
        return reservationRepository.findOverlappingWindow(tableObjectId, from, to)
                .stream().map(reservationMapper::toResponse).toList();
    }

    public ReservationResponse getReservationStatus(UUID tableObjectId, Instant at) {
        Instant target = at != null ? at : Instant.now();
        return reservationRepository.findCurrentForTable(tableObjectId, target)
                .map(reservationMapper::toResponse)
                .orElse(null);
    }

    public ReservationResponse findById(UUID id) {
        return reservationMapper.toResponse(getOrThrow(id));
    }

    @Transactional
    public ReservationResponse create(CreateReservationRequest req) {
        var tableObject = floorObjectRepository.findForUpdate(req.tableObjectId())
                .orElseThrow(() -> new NotFoundException("Table object not found: " + req.tableObjectId()));

        if (!FloorObjectService.TABLE_TYPES.contains(tableObject.getType())) {
            throw new ConflictException("Object type '" + tableObject.getType() + "' is not reservable");
        }

        UUID restaurantId = tableObject.getFloor().getRestaurant().getId();
        openingHourService.validateReservationWindow(restaurantId, req.startAt(), req.endAt());

        if (reservationRepository.existsConflict(
                req.tableObjectId(), req.startAt(), req.endAt(), null)) {
            throw new ConflictException("Reservation overlaps with an existing booking");
        }

        ReservationEntity entity = new ReservationEntity();
        entity.setTableObject(tableObject);
        entity.setGuestName(req.guestName());
        entity.setPartySize(req.partySize());
        entity.setStartAt(req.startAt());
        entity.setEndAt(req.endAt());
        entity.setNote(req.note());
        return reservationMapper.toResponse(reservationRepository.save(entity));
    }

    @Transactional
    public ReservationResponse update(UUID id, UpdateReservationRequest req) {
        ReservationEntity entity = getOrThrow(id);

        Instant from = req.startAt() != null ? req.startAt() : entity.getStartAt();
        Instant to   = req.endAt()   != null ? req.endAt()   : entity.getEndAt();

        if (req.startAt() != null || req.endAt() != null) {
            UUID restaurantId = entity.getTableObject().getFloor().getRestaurant().getId();
            openingHourService.validateReservationWindow(restaurantId, from, to);
        }

        if (reservationRepository.existsConflict(entity.getTableObject().getId(), from, to, id)) {
            throw new ConflictException("Updated time window overlaps with an existing booking");
        }

        if (req.guestName() != null) entity.setGuestName(req.guestName());
        if (req.partySize() != null) entity.setPartySize(req.partySize());
        if (req.startAt() != null) entity.setStartAt(req.startAt());
        if (req.endAt() != null) entity.setEndAt(req.endAt());
        if (req.note() != null) entity.setNote(req.note());
        return reservationMapper.toResponse(reservationRepository.save(entity));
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

}
