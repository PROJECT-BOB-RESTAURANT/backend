package com.bob.backend.mapper;

import com.bob.backend.dto.MenuItemResponse;
import com.bob.backend.entity.MenuItemEntity;
import org.springframework.stereotype.Component;

@Component
public class MenuItemMapper {

    public MenuItemResponse toResponse(MenuItemEntity entity) {
        return new MenuItemResponse(
                entity.getId(),
                entity.getFolder().getId(),
                entity.getName(),
                entity.getPrice(),
                entity.getSortOrder(),
                entity.getCreatedAt()
        );
    }
}
