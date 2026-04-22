package com.bob.backend.service;

import com.bob.backend.dto.CreateReservationRequest;
import com.bob.backend.dto.ReservationResponse;
import com.bob.backend.dto.UpdateReservationRequest;
import com.bob.backend.entity.FloorEntity;
import com.bob.backend.entity.FloorObjectEntity;
import com.bob.backend.entity.ReservationEntity;
import com.bob.backend.entity.RestaurantEntity;
import com.bob.backend.exception.custom.ConflictException;
import com.bob.backend.mapper.ReservationMapper;
import com.bob.backend.repository.FloorObjectRepository;
import com.bob.backend.repository.ReservationRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private FloorObjectRepository floorObjectRepository;

    @Mock
    private OpeningHourService openingHourService;

    @Mock
    private ReservationMapper reservationMapper;

    @InjectMocks
    private ReservationService reservationService;

    @Nested
    @DisplayName("Create Reservation")
    class CreateReservation {

        @Test
        void shouldValidateWindowAndSaveWhenInputIsValid() {
            UUID restaurantId = UUID.randomUUID();
            UUID tableId = UUID.randomUUID();
            Instant startAt = Instant.parse("2026-04-21T20:00:00Z");
            Instant endAt = Instant.parse("2026-04-21T21:30:00Z");

            FloorObjectEntity table = tableObject(tableId, restaurantId, "square_table");
            CreateReservationRequest request = new CreateReservationRequest(
                    tableId,
                    "John Doe",
                    4,
                    startAt,
                    endAt,
                    "Birthday"
            );

            ReservationEntity savedEntity = new ReservationEntity();
            savedEntity.setId(UUID.randomUUID());
            savedEntity.setTableObject(table);
            savedEntity.setGuestName("John Doe");
            savedEntity.setPartySize(4);
            savedEntity.setStartAt(startAt);
            savedEntity.setEndAt(endAt);
            savedEntity.setNote("Birthday");

            ReservationResponse response = new ReservationResponse(
                    savedEntity.getId(),
                    tableId,
                    "John Doe",
                    4,
                    startAt,
                    endAt,
                    "Birthday",
                    Instant.parse("2026-04-21T10:00:00Z")
            );

            when(floorObjectRepository.findForUpdate(tableId)).thenReturn(Optional.of(table));
            when(reservationRepository.existsConflict(tableId, startAt, endAt, null)).thenReturn(false);
            when(reservationRepository.save(any(ReservationEntity.class))).thenReturn(savedEntity);
            when(reservationMapper.toResponse(savedEntity)).thenReturn(response);

            ReservationResponse result = reservationService.create(request);

            assertEquals(response, result);
            verify(openingHourService).validateReservationWindow(restaurantId, startAt, endAt);

            ArgumentCaptor<ReservationEntity> captor = ArgumentCaptor.forClass(ReservationEntity.class);
            verify(reservationRepository).save(captor.capture());
            ReservationEntity created = captor.getValue();
            assertEquals("John Doe", created.getGuestName());
            assertEquals(4, created.getPartySize());
            assertEquals(startAt, created.getStartAt());
            assertEquals(endAt, created.getEndAt());
            assertEquals("Birthday", created.getNote());
        }

        @Test
        void shouldRejectNonReservableObjectTypeBeforeValidation() {
            UUID restaurantId = UUID.randomUUID();
            UUID tableId = UUID.randomUUID();
            Instant startAt = Instant.parse("2026-04-21T20:00:00Z");
            Instant endAt = Instant.parse("2026-04-21T21:00:00Z");

            FloorObjectEntity object = tableObject(tableId, restaurantId, "custom_rectangle");
            CreateReservationRequest request = new CreateReservationRequest(
                    tableId,
                    "John Doe",
                    2,
                    startAt,
                    endAt,
                    ""
            );

            when(floorObjectRepository.findForUpdate(tableId)).thenReturn(Optional.of(object));

            ConflictException exception = assertThrows(ConflictException.class, () -> reservationService.create(request));

            assertEquals("Object type 'custom_rectangle' is not reservable", exception.getMessage());
            verify(openingHourService, never()).validateReservationWindow(any(), any(), any());
            verify(reservationRepository, never()).existsConflict(any(), any(), any(), any());
        }

        @Test
        void shouldRejectWhenReservationOverlapsExistingBooking() {
            UUID restaurantId = UUID.randomUUID();
            UUID tableId = UUID.randomUUID();
            Instant startAt = Instant.parse("2026-04-21T20:00:00Z");
            Instant endAt = Instant.parse("2026-04-21T21:00:00Z");

            FloorObjectEntity table = tableObject(tableId, restaurantId, "round_table");
            CreateReservationRequest request = new CreateReservationRequest(
                    tableId,
                    "John Doe",
                    2,
                    startAt,
                    endAt,
                    ""
            );

            when(floorObjectRepository.findForUpdate(tableId)).thenReturn(Optional.of(table));
            when(reservationRepository.existsConflict(tableId, startAt, endAt, null)).thenReturn(true);

            ConflictException exception = assertThrows(ConflictException.class, () -> reservationService.create(request));

            assertEquals("Reservation overlaps with an existing booking", exception.getMessage());
            verify(openingHourService).validateReservationWindow(restaurantId, startAt, endAt);
            verify(reservationRepository, never()).save(any());
        }
    }

    @Nested
    @DisplayName("Update Reservation")
    class UpdateReservation {

        @Test
        void shouldValidateMergedIntervalWhenTimeIsChanged() {
            UUID restaurantId = UUID.randomUUID();
            UUID tableId = UUID.randomUUID();
            UUID reservationId = UUID.randomUUID();
            Instant oldStart = Instant.parse("2026-04-21T20:00:00Z");
            Instant oldEnd = Instant.parse("2026-04-21T22:00:00Z");
            Instant newStart = Instant.parse("2026-04-21T21:00:00Z");

            ReservationEntity entity = reservationEntity(reservationId, tableId, restaurantId, oldStart, oldEnd);
            UpdateReservationRequest request = new UpdateReservationRequest(
                    "Updated Name",
                    5,
                    newStart,
                    null,
                    "Updated Note"
            );

            ReservationResponse response = new ReservationResponse(
                    reservationId,
                    tableId,
                    "Updated Name",
                    5,
                    newStart,
                    oldEnd,
                    "Updated Note",
                    Instant.parse("2026-04-21T10:00:00Z")
            );

            when(reservationRepository.findById(reservationId)).thenReturn(Optional.of(entity));
            when(reservationRepository.existsConflict(tableId, newStart, oldEnd, reservationId)).thenReturn(false);
            when(reservationRepository.save(entity)).thenReturn(entity);
            when(reservationMapper.toResponse(entity)).thenReturn(response);

            ReservationResponse result = reservationService.update(reservationId, request);

            assertEquals(response, result);
            verify(openingHourService).validateReservationWindow(restaurantId, newStart, oldEnd);
        }

        @Test
        void shouldSkipOpeningWindowValidationWhenTimeIsNotChanged() {
            UUID restaurantId = UUID.randomUUID();
            UUID tableId = UUID.randomUUID();
            UUID reservationId = UUID.randomUUID();
            Instant oldStart = Instant.parse("2026-04-21T20:00:00Z");
            Instant oldEnd = Instant.parse("2026-04-21T22:00:00Z");

            ReservationEntity entity = reservationEntity(reservationId, tableId, restaurantId, oldStart, oldEnd);
            UpdateReservationRequest request = new UpdateReservationRequest(
                    "Updated Name",
                    5,
                    null,
                    null,
                    "Updated Note"
            );

            when(reservationRepository.findById(reservationId)).thenReturn(Optional.of(entity));
            when(reservationRepository.existsConflict(tableId, oldStart, oldEnd, reservationId)).thenReturn(false);
            when(reservationRepository.save(entity)).thenReturn(entity);
            when(reservationMapper.toResponse(entity)).thenReturn(new ReservationResponse(
                    reservationId,
                    tableId,
                    "Updated Name",
                    5,
                    oldStart,
                    oldEnd,
                    "Updated Note",
                    Instant.parse("2026-04-21T10:00:00Z")
            ));

            reservationService.update(reservationId, request);

            verify(openingHourService, never()).validateReservationWindow(any(), any(), any());
        }

        @Test
        void shouldRejectUpdateWhenWindowOverlaps() {
            UUID restaurantId = UUID.randomUUID();
            UUID tableId = UUID.randomUUID();
            UUID reservationId = UUID.randomUUID();
            Instant oldStart = Instant.parse("2026-04-21T20:00:00Z");
            Instant oldEnd = Instant.parse("2026-04-21T22:00:00Z");
            Instant newStart = Instant.parse("2026-04-21T21:00:00Z");
            Instant newEnd = Instant.parse("2026-04-21T23:00:00Z");

            ReservationEntity entity = reservationEntity(reservationId, tableId, restaurantId, oldStart, oldEnd);
            UpdateReservationRequest request = new UpdateReservationRequest(
                    null,
                    null,
                    newStart,
                    newEnd,
                    null
            );

            when(reservationRepository.findById(reservationId)).thenReturn(Optional.of(entity));
            when(reservationRepository.existsConflict(tableId, newStart, newEnd, reservationId)).thenReturn(true);

            ConflictException exception = assertThrows(ConflictException.class, () -> reservationService.update(reservationId, request));

            assertEquals("Updated time window overlaps with an existing booking", exception.getMessage());
            verify(openingHourService).validateReservationWindow(restaurantId, newStart, newEnd);
            verify(reservationRepository, never()).save(any());
        }
    }

    private FloorObjectEntity tableObject(UUID tableObjectId, UUID restaurantId, String type) {
        RestaurantEntity restaurant = new RestaurantEntity();
        restaurant.setId(restaurantId);

        FloorEntity floor = new FloorEntity();
        floor.setRestaurant(restaurant);

        FloorObjectEntity tableObject = new FloorObjectEntity();
        tableObject.setId(tableObjectId);
        tableObject.setType(type);
        tableObject.setFloor(floor);
        return tableObject;
    }

    private ReservationEntity reservationEntity(
            UUID reservationId,
            UUID tableObjectId,
            UUID restaurantId,
            Instant startAt,
            Instant endAt
    ) {
        ReservationEntity entity = new ReservationEntity();
        entity.setId(reservationId);
        entity.setTableObject(tableObject(tableObjectId, restaurantId, "square_table"));
        entity.setGuestName("Original Name");
        entity.setPartySize(3);
        entity.setStartAt(startAt);
        entity.setEndAt(endAt);
        entity.setNote("Original Note");
        return entity;
    }
}
