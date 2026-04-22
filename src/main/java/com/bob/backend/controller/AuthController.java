package com.bob.backend.controller;

import com.bob.backend.dto.CreateUserRequest;
import com.bob.backend.dto.LoginRequest;
import com.bob.backend.dto.TokenResponse;
import com.bob.backend.dto.UpdateUserRequest;
import com.bob.backend.dto.UserResponse;
import com.bob.backend.exception.api.ApiEnvelope;
import com.bob.backend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Validated
public class AuthController {
    private final UserService userService;

    @GetMapping("/users")
    public ResponseEntity<ApiEnvelope<List<UserResponse>>> listUsers(
            @RequestParam(name = "query", required = false) String query
    ) {
        List<UserResponse> users = userService.listUsers(query);
        return ResponseEntity.ok(ApiEnvelope.of(users));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiEnvelope<TokenResponse>> login(@Valid @RequestBody LoginRequest request) {
        TokenResponse token = userService.login(request);
        return ResponseEntity.ok(ApiEnvelope.of(token));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiEnvelope<UserResponse>> register(@Valid @RequestBody CreateUserRequest request) {
        UserResponse created = userService.create(request);
        URI location = URI.create("/api/v1/auth/users/" + created.id());
        return ResponseEntity.created(location).body(ApiEnvelope.of(created));
    }

    @PatchMapping("/users/{userId}")
    public ResponseEntity<ApiEnvelope<UserResponse>> updateUser(
            @PathVariable UUID userId,
            @Valid @RequestBody UpdateUserRequest request
    ) {
        return ResponseEntity.ok(ApiEnvelope.of(userService.update(userId, request)));
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID userId) {
        userService.delete(userId);
        return ResponseEntity.noContent().build();
    }
}



