package com.bob.backend.service;

import com.bob.backend.dto.CreateUserRequest;
import com.bob.backend.dto.LoginRequest;
import com.bob.backend.dto.TokenResponse;
import com.bob.backend.dto.UserResponse;
import com.bob.backend.entity.UserEntity;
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
        user.setUsername(request.username());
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

<<<<<<< HEAD
    public List<UserResponse> listUsers(String query) {
        String normalized = query == null ? "" : query.trim();
        List<UserEntity> users = normalized.isEmpty()
                ? userRepository.findAll().stream().sorted((a, b) -> a.getUsername().compareToIgnoreCase(b.getUsername())).toList()
                : userRepository.findByUsernameContainingIgnoreCaseOrderByUsernameAsc(normalized);

        return users.stream().map(userMapper::toResponse).toList();
    }

    public LoginResponse login(LoginRequest request) {
=======
    public TokenResponse login(LoginRequest request) {
>>>>>>> 5d08642269fb0919938c1b5270a50b19fbc205c0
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
}





