package com.bob.backend.service;

import com.bob.backend.entity.OpeningHourEntity;
import com.bob.backend.entity.OpeningHourOverrideEntity;
import com.bob.backend.exception.custom.ConflictException;
import com.bob.backend.mapper.OpeningHourMapper;
import com.bob.backend.mapper.OpeningHourOverrideMapper;
import com.bob.backend.repository.OpeningHourOverrideRepository;
import com.bob.backend.repository.OpeningHourRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OpeningHourServiceReservationValidationTest {

    @Mock
    private OpeningHourRepository openingHourRepository;

    @Mock
    private OpeningHourOverrideRepository openingHourOverrideRepository;

    @Mock
    private RestaurantService restaurantService;

    @Mock
    private OpeningHourMapper openingHourMapper;

    @Mock
    private OpeningHourOverrideMapper openingHourOverrideMapper;

    @InjectMocks
    private OpeningHourService openingHourService;

    @Nested
    @DisplayName("Regular Windows")
    class RegularWindows {

        @Test
        void shouldAllowReservationInsideRegularWindow() {
            UUID restaurantId = UUID.randomUUID();
            LocalDate serviceDate = LocalDate.of(2026, 4, 21);
            Instant startAt = atLocal("2026-04-21T12:00");
            Instant endAt = atLocal("2026-04-21T13:30");

            stubWeeklyOpening(restaurantId, serviceDate, opening(false, "10:00", "22:00"));
            stubWeeklyOpening(restaurantId, serviceDate.minusDays(1), Optional.empty());

            assertDoesNotThrow(() -> openingHourService.validateReservationWindow(restaurantId, startAt, endAt));
        }

        @Test
        void shouldRejectReservationOutsideRegularWindow() {
            UUID restaurantId = UUID.randomUUID();
            LocalDate serviceDate = LocalDate.of(2026, 4, 21);
            Instant startAt = atLocal("2026-04-21T09:00");
            Instant endAt = atLocal("2026-04-21T11:00");

            stubWeeklyOpening(restaurantId, serviceDate, opening(false, "10:00", "22:00"));
            stubWeeklyOpening(restaurantId, serviceDate.minusDays(1), Optional.empty());

            ConflictException exception = assertThrows(
                    ConflictException.class,
                    () -> openingHourService.validateReservationWindow(restaurantId, startAt, endAt)
            );

            assertTrue(exception.getMessage().contains("opening hours"));
        }
    }

    @Nested
    @DisplayName("Overnight Windows")
    class OvernightWindows {

        @Test
        void shouldAllowCrossMidnightReservationInsideOvernightWindow() {
            UUID restaurantId = UUID.randomUUID();
            LocalDate serviceDate = LocalDate.of(2026, 4, 21);
            Instant startAt = atLocal("2026-04-21T23:00");
            Instant endAt = atLocal("2026-04-22T02:30");

            stubWeeklyOpening(restaurantId, serviceDate, opening(false, "22:00", "04:00"));
            stubWeeklyOpening(restaurantId, serviceDate.minusDays(1), Optional.empty());

            assertDoesNotThrow(() -> openingHourService.validateReservationWindow(restaurantId, startAt, endAt));
        }

        @Test
        void shouldAllowAfterMidnightReservationFromPreviousServiceDateWindow() {
            UUID restaurantId = UUID.randomUUID();
            LocalDate startDate = LocalDate.of(2026, 4, 22);
            LocalDate previousDate = startDate.minusDays(1);
            Instant startAt = atLocal("2026-04-22T01:00");
            Instant endAt = atLocal("2026-04-22T03:30");

            stubWeeklyOpening(restaurantId, startDate, Optional.empty());
            stubWeeklyOpening(restaurantId, previousDate, opening(false, "22:00", "04:00"));

            assertDoesNotThrow(() -> openingHourService.validateReservationWindow(restaurantId, startAt, endAt));
        }

        @Test
        void shouldRejectCrossMidnightReservationOutsideOvernightWindow() {
            UUID restaurantId = UUID.randomUUID();
            LocalDate serviceDate = LocalDate.of(2026, 4, 21);
            Instant startAt = atLocal("2026-04-21T23:00");
            Instant endAt = atLocal("2026-04-22T05:00");

            stubWeeklyOpening(restaurantId, serviceDate, opening(false, "22:00", "04:00"));
            stubWeeklyOpening(restaurantId, serviceDate.minusDays(1), Optional.empty());

            ConflictException exception = assertThrows(
                    ConflictException.class,
                    () -> openingHourService.validateReservationWindow(restaurantId, startAt, endAt)
            );

            assertTrue(exception.getMessage().contains("opening hours"));
        }
    }

    @Nested
    @DisplayName("Closed Or Missing Configuration")
    class ClosedOrMissingConfiguration {

        @Test
        void shouldRejectWhenIntervalIsNotPositive() {
            UUID restaurantId = UUID.randomUUID();
            Instant startAt = atLocal("2026-04-21T12:00");
            Instant endAt = atLocal("2026-04-21T12:00");

            ConflictException exception = assertThrows(
                    ConflictException.class,
                    () -> openingHourService.validateReservationWindow(restaurantId, startAt, endAt)
            );

            assertTrue(exception.getMessage().contains("after start time"));
        }

        @Test
        void shouldRejectWhenDateOverrideMarksDayClosed() {
            UUID restaurantId = UUID.randomUUID();
            LocalDate serviceDate = LocalDate.of(2026, 4, 21);
            Instant startAt = atLocal("2026-04-21T12:00");
            Instant endAt = atLocal("2026-04-21T13:00");

            when(openingHourOverrideRepository.findByRestaurantIdAndServiceDate(restaurantId, serviceDate))
                    .thenReturn(Optional.of(openingOverride(true, "10:00", "22:00")));
            when(openingHourOverrideRepository.findByRestaurantIdAndServiceDate(restaurantId, serviceDate.minusDays(1)))
                    .thenReturn(Optional.empty());
            stubWeeklyOpening(restaurantId, serviceDate.minusDays(1), Optional.empty());

            ConflictException exception = assertThrows(
                    ConflictException.class,
                    () -> openingHourService.validateReservationWindow(restaurantId, startAt, endAt)
            );

            assertTrue(exception.getMessage().contains("closed"));
        }

        @Test
        void shouldRejectWhenNoWindowConfiguredForCurrentOrPreviousServiceDate() {
            UUID restaurantId = UUID.randomUUID();
            LocalDate serviceDate = LocalDate.of(2026, 4, 21);
            Instant startAt = atLocal("2026-04-21T12:00");
            Instant endAt = atLocal("2026-04-21T13:00");

            stubWeeklyOpening(restaurantId, serviceDate, Optional.empty());
            stubWeeklyOpening(restaurantId, serviceDate.minusDays(1), Optional.empty());

            ConflictException exception = assertThrows(
                    ConflictException.class,
                    () -> openingHourService.validateReservationWindow(restaurantId, startAt, endAt)
            );

            assertTrue(exception.getMessage().contains("closed"));
        }
    }

    private void stubWeeklyOpening(UUID restaurantId, LocalDate serviceDate, Optional<OpeningHourEntity> opening) {
        when(openingHourOverrideRepository.findByRestaurantIdAndServiceDate(restaurantId, serviceDate))
                .thenReturn(Optional.empty());
        when(openingHourRepository.findByRestaurantIdAndDayOfWeek(restaurantId, (short) serviceDate.getDayOfWeek().getValue()))
                .thenReturn(opening);
    }

    private Optional<OpeningHourEntity> opening(boolean closed, String open, String close) {
        OpeningHourEntity entity = new OpeningHourEntity();
        entity.setClosed(closed);
        entity.setOpenTime(LocalTime.parse(open));
        entity.setCloseTime(LocalTime.parse(close));
        return Optional.of(entity);
    }

    private OpeningHourOverrideEntity openingOverride(boolean closed, String open, String close) {
        OpeningHourOverrideEntity entity = new OpeningHourOverrideEntity();
        entity.setClosed(closed);
        entity.setOpenTime(LocalTime.parse(open));
        entity.setCloseTime(LocalTime.parse(close));
        return entity;
    }

    private Instant atLocal(String localDateTime) {
        return LocalDateTime.parse(localDateTime).atZone(ZoneId.systemDefault()).toInstant();
    }
}
