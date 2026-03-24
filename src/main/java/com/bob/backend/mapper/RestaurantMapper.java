package com.bob.backend.mapper;

import com.bob.backend.dto.RestaurantResponse;
import com.bob.backend.entity.RestaurantEntity;
import org.springframework.stereotype.Component;

@Component
public class RestaurantMapper {

    public RestaurantResponse toResponse(RestaurantEntity entity) {
        return new RestaurantResponse(
                entity.getId(),
                entity.getName(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
