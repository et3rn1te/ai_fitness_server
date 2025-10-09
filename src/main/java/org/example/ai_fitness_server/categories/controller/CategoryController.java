package org.example.ai_fitness_server.categories.controller;

import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.categories.dto.*;
import org.example.ai_fitness_server.categories.service.CategoryService;
import org.example.ai_fitness_server.core.api.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/body-parts")
    public ResponseEntity<ApiResponse<List<BodyPartDto>>> getAllBodyPartsWithImage() {
        List<BodyPartDto> results = categoryService.findAllBodyParts();

        ApiResponse<List<BodyPartDto>> response = ApiResponse.<List<BodyPartDto>>builder()
                .success(true)
                .data(results)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/body-parts/simple")
    public ResponseEntity<ApiResponse<List<CategoryDto>>> getAllBodyPartsSimple() {
        List<CategoryDto> results = categoryService.findAllBodyPartsAsCategories();

        ApiResponse<List<CategoryDto>> response = ApiResponse.<List<CategoryDto>>builder()
                .success(true)
                .data(results)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/workout-types")
    public ResponseEntity<ApiResponse<List<CategoryDto>>> getAllWorkoutTypes() {
        List<CategoryDto> results = categoryService.findAllWorkoutTypes();

        ApiResponse<List<CategoryDto>> response = ApiResponse.<List<CategoryDto>>builder()
                .success(true)
                .data(results)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/exercise-types")
    public ResponseEntity<ApiResponse<List<CategoryDto>>> getAllExerciseTypes() {
        List<CategoryDto> results = categoryService.findAllExerciseTypes();

        ApiResponse<List<CategoryDto>> response = ApiResponse.<List<CategoryDto>>builder()
                .success(true)
                .data(results)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/equipments")
    public ResponseEntity<ApiResponse<List<CategoryDto>>> getAllEquipments() {
        List<CategoryDto> results = categoryService.findAllEquipments();

        ApiResponse<List<CategoryDto>> response = ApiResponse.<List<CategoryDto>>builder()
                .success(true)
                .data(results)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }
}
