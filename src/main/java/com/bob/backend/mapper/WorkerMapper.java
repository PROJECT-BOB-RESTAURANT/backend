package com.bob.backend.mapper;

import com.bob.backend.dto.WorkerResponse;
import com.bob.backend.entity.WorkerEntity;
import org.springframework.stereotype.Component;

@Component
public class WorkerMapper {

    public WorkerResponse toResponse(WorkerEntity entity) {
        return new WorkerResponse(
                entity.getId(),
                entity.getRestaurant().getId(),
                entity.getUser().getId(),
                entity.getName(),
                entity.getRole(),
                entity.getCreatedAt()
        );
    }
}
