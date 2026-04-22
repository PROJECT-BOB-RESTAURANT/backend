package com.bob.backend.service;

import com.bob.backend.dto.CreateUserRequest;
import com.bob.backend.dto.LoginRequest;
import com.bob.backend.dto.TokenResponse;
import com.bob.backend.dto.UpdateUserRequest;
import com.bob.backend.dto.UserResponse;
import com.bob.backend.entity.UserEntity;
import com.bob.backend.exception.custom.ConflictException;
import com.bob.backend.exception.custom.InvalidCredentialsException;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.UserMapper;
import com.bob.backend.model.UserRole;
import com.bob.backend.repository.UserRepository;
import com.bob.backend.security.JwtTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public UserResponse create(CreateUserRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username already exists");
        }

        UserEntity user = new UserEntity();
        String normalizedUsername = request.username().trim();
        user.setUsername(normalizedUsername);
        String normalizedName = StringUtils.hasText(request.name()) ? request.name().trim() : normalizedUsername;
        user.setName(normalizedName);
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(request.role() == null ? UserRole.STAFF : request.role());

        UserEntity saved = userRepository.save(user);
        return userMapper.toResponse(saved);
    }

    public UserResponse findById(UUID userId) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        return userMapper.toResponse(user);
    }

    public List<UserResponse> listUsers(String query) {
        String normalized = query == null ? "" : query.trim();
        List<UserEntity> users = normalized.isEmpty()
                ? userRepository.findAll().stream().sorted((a, b) -> a.getUsername().compareToIgnoreCase(b.getUsername())).toList()
                : userRepository.findByUsernameContainingIgnoreCaseOrderByUsernameAsc(normalized);

        return users.stream().map(userMapper::toResponse).toList();
    }

    public TokenResponse login(LoginRequest request) {
        UserEntity user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid username or password");
        }

        String token = jwtTokenService.generateToken(user);

        return new TokenResponse(
                token,
                "Bearer",
                jwtTokenService.extractExpiresAt(token),
                user.getId(),
                user.getUsername(),
                user.getRole()
        );
    }

    public UserEntity findByIdEntity(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    public UserResponse update(UUID userId, UpdateUserRequest request) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (StringUtils.hasText(request.name())) {
            user.setName(request.name().trim());
        }

        if (StringUtils.hasText(request.username())) {
            String normalizedUsername = request.username().trim();
            userRepository.findByUsername(normalizedUsername)
                    .filter(existing -> !existing.getId().equals(userId))
                    .ifPresent(existing -> {
                        throw new ConflictException("Username already exists");
                    });
            user.setUsername(normalizedUsername);
        }

        if (StringUtils.hasText(request.password())) {
            user.setPassword(passwordEncoder.encode(request.password()));
        }

        if (request.role() != null) {
            if (user.getRole() == UserRole.ADMIN
                    && request.role() != UserRole.ADMIN
                    && !userRepository.existsByRoleAndIdNot(UserRole.ADMIN, user.getId())) {
                throw new ConflictException("Cannot change role of the last admin user");
            }
            user.setRole(request.role());
        }

        return userMapper.toResponse(userRepository.save(user));
    }

    public void delete(UUID userId) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (user.getRole() == UserRole.ADMIN
                && !userRepository.existsByRoleAndIdNot(UserRole.ADMIN, user.getId())) {
            throw new ConflictException("Cannot delete the last admin user");
        }

        userRepository.delete(user);
    }
}





