package com.bob.backend.mapper;

import com.bob.backend.dto.ReservationResponse;
import com.bob.backend.entity.ReservationEntity;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {

    public ReservationResponse toResponse(ReservationEntity entity) {
        return new ReservationResponse(
                entity.getId(),
                entity.getTableObject().getId(),
                entity.getGuestName(),
                entity.getPartySize(),
                entity.getStartAt(),
                entity.getEndAt(),
                entity.getNote(),
                entity.getCreatedAt()
        );
    }
}
