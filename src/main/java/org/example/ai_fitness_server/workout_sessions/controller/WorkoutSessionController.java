package org.example.ai_fitness_server.workout_sessions.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.core.api.ApiResponse;
import org.example.ai_fitness_server.user.model.User;
import org.example.ai_fitness_server.workout_sessions.dto.*;
import org.example.ai_fitness_server.workout_sessions.service.WorkoutSessionService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/workout-sessions")
@RequiredArgsConstructor
public class WorkoutSessionController {

    private final WorkoutSessionService workoutSessionService;

    /**
     * Create a new workout session
     * POST /api/workout-sessions
     */
    @PostMapping
    public ResponseEntity<ApiResponse<WorkoutSessionResponse>> createSession(
            Authentication authentication,
            @Valid @RequestBody CreateWorkoutSessionRequest request) {

        Long userId = getUserIdFromAuth(authentication);

        WorkoutSessionResponse result = workoutSessionService.createSession(userId, request);

        ApiResponse<WorkoutSessionResponse> response = ApiResponse.<WorkoutSessionResponse>builder()
                .success(true)
                .message("Workout session created successfully")
                .data(result)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get user's workout history
     * GET /api/workout-sessions
     * Optional query params: from, to (ISO DateTime format)
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<WorkoutSessionResponse>>> getUserSessions(
            Authentication authentication,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {

        Long userId = getUserIdFromAuth(authentication);

        List<WorkoutSessionResponse> results = workoutSessionService.getUserSessions(userId, from, to);

        ApiResponse<List<WorkoutSessionResponse>> response = ApiResponse.<List<WorkoutSessionResponse>>builder()
                .success(true)
                .data(results)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    /**
     * Get workout statistics
     * GET /api/workout-sessions/stats?period=week
     * period: week | month | all
     */
    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<WorkoutStatsResponse>> getStats(
            Authentication authentication,
            @RequestParam(defaultValue = "all") String period) {

        Long userId = getUserIdFromAuth(authentication);

        WorkoutStatsResponse result = workoutSessionService.getStats(userId, period);

        ApiResponse<WorkoutStatsResponse> response = ApiResponse.<WorkoutStatsResponse>builder()
                .success(true)
                .data(result)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    /**
     * Delete a workout session
     * DELETE /api/workout-sessions/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSession(
            Authentication authentication,
            @PathVariable Long id) {

        Long userId = getUserIdFromAuth(authentication);

        workoutSessionService.deleteSession(id, userId);

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .success(true)
                .message("Workout session deleted successfully")
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    // ========== HELPER METHOD ==========

    private Long getUserIdFromAuth(Authentication authentication) {
        // Assuming you have a UserPrincipal or similar
        // Adjust based on your security configuration
        User user = (User) authentication.getPrincipal();
        return user.getId();
    }
}
