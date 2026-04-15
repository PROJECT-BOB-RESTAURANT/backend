package com.bob.backend.mapper;

import com.bob.backend.dto.OpeningHourOverrideResponse;
import com.bob.backend.entity.OpeningHourOverrideEntity;
import org.springframework.stereotype.Component;

@Component
public class OpeningHourOverrideMapper {

    public OpeningHourOverrideResponse toResponse(OpeningHourOverrideEntity entity) {
        return new OpeningHourOverrideResponse(
                entity.getId(),
                entity.getRestaurant().getId(),
                entity.getServiceDate(),
                entity.getOpenTime(),
                entity.getCloseTime(),
                entity.isClosed()
        );
    }
}
