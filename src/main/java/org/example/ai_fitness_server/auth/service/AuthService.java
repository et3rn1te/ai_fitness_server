package org.example.ai_fitness_server.auth.service;

import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.auth.dto.AuthResponse;
import org.example.ai_fitness_server.auth.dto.LoginRequest;
import org.example.ai_fitness_server.auth.dto.RegisterRequest;
import org.example.ai_fitness_server.auth.model.InvalidToken;
import org.example.ai_fitness_server.auth.repository.InvalidTokenRepository;
import org.example.ai_fitness_server.core.exception.AppException;
import org.example.ai_fitness_server.core.exception.ErrorCode;
import org.example.ai_fitness_server.user.model.Role;
import org.example.ai_fitness_server.user.model.User;
import org.example.ai_fitness_server.user.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final InvalidTokenRepository invalidTokenRepository;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        // 1. Check if user already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new AppException(ErrorCode.EMAIL_ALREADY_EXISTS);
        }

        // 2. Create new user
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER) // Default role
                .createdAt(LocalDateTime.now())
                .build();

        // 3. Save user to database
        User savedUser = userRepository.save(user);

        // 4. Generate JWT token
        String jwtToken = jwtService.generateToken(savedUser);

        // 5. Return AuthResponse
        return AuthResponse.builder()
                .accessToken(jwtToken)
                .userId(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .build();
    }

    @Transactional
    public AuthResponse login(LoginRequest request) {
        try {
            // 1. Authenticate user with Spring Security
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        } catch (BadCredentialsException e) {
            // 2. If authentication fails, throw our custom exception
            throw new AppException(ErrorCode.INVALID_CREDENTIALS);
        }

        // 3. If authentication is successful, find the user
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND)); // Should not happen if auth passed

        // 4. Update last login time
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        // 5. Generate JWT token
        String jwtToken = jwtService.generateToken(user);

        // 6. Return AuthResponse
        return AuthResponse.builder()
                .accessToken(jwtToken)
                .userId(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }

    @Transactional
    public void logout(String authHeader) {
        if (!StringUtils.hasText(authHeader) || !authHeader.startsWith("Bearer ")) {
            // No token provided, nothing to do
            return;
        }

        final String token = authHeader.substring(7);

        // 1. Check if token is already invalidated
        if (invalidTokenRepository.existsByToken(token)) {
            // Token is already in the deny-list
            return;
        }

        // 2. Get token expiration date
        Date expirationDate;
        try {
            expirationDate = jwtService.extractExpiration(token);
        } catch (Exception e) {
            // Token is invalid, expired, or unparseable.
            // We don't need to invalidate it if it's already invalid.
            return;
        }

        // 3. Save the token to the deny-list
        InvalidToken invalidToken = InvalidToken.builder()
                .token(token)
                .expiryDate(expirationDate.toInstant())
                .build();

        invalidTokenRepository.save(invalidToken);
    }
}
