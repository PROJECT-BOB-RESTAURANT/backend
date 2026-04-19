package com.bob.backend.mapper;

import com.bob.backend.dto.LoginResponse;
import com.bob.backend.dto.UserResponse;
import com.bob.backend.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserResponse toResponse(UserEntity entity) {
        if (entity == null) {
            return null;
        }
        return new UserResponse(
                entity.getId(),
                entity.getName(),
                entity.getUsername(),
                entity.getRole(),
                entity.getCreatedAt()
        );
    }

    public LoginResponse toLoginResponse(UserEntity entity) {
        if (entity == null) {
            return null;
        }
        return new LoginResponse(
                entity.getId(),
                entity.getUsername(),
                entity.getRole()
        );
    }
}



