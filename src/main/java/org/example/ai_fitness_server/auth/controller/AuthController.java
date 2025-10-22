package org.example.ai_fitness_server.auth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.auth.dto.*;
import org.example.ai_fitness_server.core.api.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        AuthResponse result = authService.authenticate(loginRequest);
        ApiResponse<AuthResponse> response = ApiResponse.<AuthResponse>builder()
                .success(true)
                .data(result)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        authService.register(registerRequest);

        URI location = ServletUriComponentsBuilder
                .fromCurrentContextPath().path("/user/me")
                .build().toUri();

        ApiResponse<String> response = ApiResponse.<String>builder()
                .success(true)
                .data("User registered successfully")
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.created(location).body(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logoutUser(@Valid @RequestBody LogoutRequest logoutRequest) {
        authService.logout(logoutRequest);

        ApiResponse<String> response = ApiResponse.<String>builder()
                .success(true)
                .data("User logged out successfully")
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }
}
