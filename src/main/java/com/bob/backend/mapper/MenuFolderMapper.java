package com.bob.backend.mapper;

import com.bob.backend.dto.MenuFolderResponse;
import com.bob.backend.entity.MenuFolderEntity;
import org.springframework.stereotype.Component;

@Component
public class MenuFolderMapper {

    public MenuFolderResponse toResponse(MenuFolderEntity entity) {
        return new MenuFolderResponse(
                entity.getId(),
                entity.getRestaurant().getId(),
                entity.getParentFolder() != null ? entity.getParentFolder().getId() : null,
                entity.getName(),
                entity.getSortOrder(),
                entity.getCreatedAt()
        );
    }
}
