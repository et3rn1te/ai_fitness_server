package org.example.ai_fitness_server.workouts.controller;

import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.categories.model.*;
import org.example.ai_fitness_server.core.api.ApiResponse;
import org.example.ai_fitness_server.workouts.dto.WorkoutDetailResponse;
import org.example.ai_fitness_server.workouts.dto.WorkoutSummaryResponse;
import org.example.ai_fitness_server.workouts.model.*;
import org.example.ai_fitness_server.workouts.service.WorkoutService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/workouts")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService workoutService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WorkoutDetailResponse>> getWorkoutById(@PathVariable Long id) {
        WorkoutDetailResponse result = workoutService.findWorkoutById(id);

        ApiResponse<WorkoutDetailResponse> response = ApiResponse.<WorkoutDetailResponse>builder()
                .success(true)
                .data(result)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<WorkoutSummaryResponse>>> searchWorkouts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long bodyPartId,
            @RequestParam(required = false) Long workoutTypeId,
            @RequestParam(required = false) WorkoutLevel level,
            @RequestParam(required = false) DurationRange durationRange,
            @RequestParam(required = false) Boolean isCustom) {

        List<WorkoutSummaryResponse> results = workoutService.searchWorkouts(keyword, bodyPartId, workoutTypeId, level, durationRange, isCustom);

        ApiResponse<List<WorkoutSummaryResponse>> response = ApiResponse.<List<WorkoutSummaryResponse>>builder()
                .success(true)
                .data(results)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }
}
