package org.example.ai_fitness_server.exercises.controller;

import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.categories.model.*;
import org.example.ai_fitness_server.core.api.ApiResponse;
import org.example.ai_fitness_server.exercises.dto.ExerciseDetailResponse;
import org.example.ai_fitness_server.exercises.dto.ExerciseSummaryResponse;
import org.example.ai_fitness_server.exercises.model.*;
import org.example.ai_fitness_server.exercises.service.ExerciseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/exercises")
public class ExerciseController {

    private final ExerciseService exerciseService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ExerciseSummaryResponse>>> getAllExercises() {
        List<ExerciseSummaryResponse> results = exerciseService.findAllExercisesSorted();

        ApiResponse<List<ExerciseSummaryResponse>> response = ApiResponse.<List<ExerciseSummaryResponse>>builder()
                .success(true)
                .data(results)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ExerciseDetailResponse>> getWorkoutById(@PathVariable Long id) {
        ExerciseDetailResponse result = exerciseService.findExerciseById(id);

        ApiResponse<ExerciseDetailResponse> response = ApiResponse.<ExerciseDetailResponse>builder()
                .success(true)
                .data(result)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ExerciseSummaryResponse>>> searchExercises(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) List<Long> bodyPartIds,
            @RequestParam(required = false) List<ExerciseDifficulty> difficulties,
            @RequestParam(required = false) List<Long> typeIds,
            @RequestParam(required = false) List<Long> equipmentIds,
            @RequestParam(required = false) Character startsWith) {

        List<ExerciseSummaryResponse> results = exerciseService.searchExercises(
                keyword, bodyPartIds, difficulties, typeIds, equipmentIds, startsWith);

        ApiResponse<List<ExerciseSummaryResponse>> response = ApiResponse.<List<ExerciseSummaryResponse>>builder()
                .success(true)
                .data(results)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }
}