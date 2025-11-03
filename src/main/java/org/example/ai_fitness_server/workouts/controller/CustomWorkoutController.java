package org.example.ai_fitness_server.workouts.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.core.api.ApiResponse;
import org.example.ai_fitness_server.workouts.dto.*;
import org.example.ai_fitness_server.workouts.dto.custom.*;
import org.example.ai_fitness_server.workouts.service.CustomWorkoutService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/workouts/custom")
@RequiredArgsConstructor
public class CustomWorkoutController {

    private final CustomWorkoutService customWorkoutService;

    /**
     * POST /workouts/custom
     * Create a new custom workout
     */
    @PostMapping
    public ResponseEntity<ApiResponse<WorkoutDetailResponse>> createCustomWorkout(
            @Valid @RequestBody CreateCustomWorkoutRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        WorkoutDetailResponse workout = customWorkoutService.createCustomWorkout(
                request, userDetails.getUsername());

        ApiResponse<WorkoutDetailResponse> response = ApiResponse.<WorkoutDetailResponse>builder()
                .success(true)
                .data(workout)
                .message("Custom workout created successfully")
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * PUT /workouts/custom/{id}
     * Update an existing custom workout
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<WorkoutDetailResponse>> updateCustomWorkout(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCustomWorkoutRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        WorkoutDetailResponse workout = customWorkoutService.updateCustomWorkout(
                id, request, userDetails.getUsername());

        ApiResponse<WorkoutDetailResponse> response = ApiResponse.<WorkoutDetailResponse>builder()
                .success(true)
                .data(workout)
                .message("Custom workout updated successfully")
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    /**
     * DELETE /workouts/custom/{id}
     * Delete a custom workout
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCustomWorkout(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        customWorkoutService.deleteCustomWorkout(id, userDetails.getUsername());

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .success(true)
                .message("Custom workout deleted successfully")
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    /**
     * GET /workouts/custom/my
     * Get all custom workouts created by current user
     */
    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<WorkoutSummaryResponse>>> getMyCustomWorkouts(
            @AuthenticationPrincipal UserDetails userDetails) {

        List<WorkoutSummaryResponse> workouts = customWorkoutService.getMyCustomWorkouts(
                userDetails.getUsername());

        ApiResponse<List<WorkoutSummaryResponse>> response = ApiResponse.<List<WorkoutSummaryResponse>>builder()
                .success(true)
                .data(workouts)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }
}