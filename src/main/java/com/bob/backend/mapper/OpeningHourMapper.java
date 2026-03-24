package com.bob.backend.mapper;

import com.bob.backend.dto.OpeningHourResponse;
import com.bob.backend.entity.OpeningHourEntity;
import org.springframework.stereotype.Component;

@Component
public class OpeningHourMapper {

    public OpeningHourResponse toResponse(OpeningHourEntity entity) {
        return new OpeningHourResponse(
                entity.getId(),
                entity.getRestaurant().getId(),
                entity.getDayOfWeek(),
                entity.getOpenTime(),
                entity.getCloseTime(),
                entity.isClosed()
        );
    }
}
