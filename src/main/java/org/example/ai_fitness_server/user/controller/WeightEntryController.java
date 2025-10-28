package org.example.ai_fitness_server.user.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.core.api.ApiResponse;
import org.example.ai_fitness_server.user.dto.*;
import org.example.ai_fitness_server.user.model.User;
import org.example.ai_fitness_server.user.service.WeightEntryService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/weight-entries")
@RequiredArgsConstructor
public class WeightEntryController {

    private final WeightEntryService weightEntryService;

    /**
     * Create or update weight entry
     * POST /api/weight-entries
     */
    @PostMapping
    public ResponseEntity<ApiResponse<WeightEntryResponse>> createOrUpdateEntry(
            Authentication authentication,
            @Valid @RequestBody CreateWeightEntryRequest request) {

        Long userId = getUserIdFromAuth(authentication);

        WeightEntryResponse result = weightEntryService.createOrUpdateEntry(userId, request);

        ApiResponse<WeightEntryResponse> response = ApiResponse.<WeightEntryResponse>builder()
                .success(true)
                .message("Weight entry saved successfully")
                .data(result)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all weight entries
     * GET /api/weight-entries?from=2024-01-01&to=2024-01-31
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<WeightEntryResponse>>> getEntries(
            Authentication authentication,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        Long userId = getUserIdFromAuth(authentication);

        List<WeightEntryResponse> results = weightEntryService.getEntries(userId, from, to);

        ApiResponse<List<WeightEntryResponse>> response = ApiResponse.<List<WeightEntryResponse>>builder()
                .success(true)
                .data(results)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    /**
     * Get latest weight entry
     * GET /api/weight-entries/latest
     */
    @GetMapping("/latest")
    public ResponseEntity<ApiResponse<WeightEntryResponse>> getLatestEntry(
            Authentication authentication) {

        Long userId = getUserIdFromAuth(authentication);

        WeightEntryResponse result = weightEntryService.getLatestEntry(userId);

        ApiResponse<WeightEntryResponse> response = ApiResponse.<WeightEntryResponse>builder()
                .success(true)
                .data(result)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    /**
     * Get chart data
     * GET /api/weight-entries/chart-data?period=1m
     * period: 1w | 1m | 3m | 1y | all
     */
    @GetMapping("/chart-data")
    public ResponseEntity<ApiResponse<ChartDataResponse>> getChartData(
            Authentication authentication,
            @RequestParam(defaultValue = "1m") String period) {

        Long userId = getUserIdFromAuth(authentication);

        ChartDataResponse result = weightEntryService.getChartData(userId, period);

        ApiResponse<ChartDataResponse> response = ApiResponse.<ChartDataResponse>builder()
                .success(true)
                .data(result)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    /**
     * Delete weight entry
     * DELETE /api/weight-entries/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEntry(
            Authentication authentication,
            @PathVariable Long id) {

        Long userId = getUserIdFromAuth(authentication);

        weightEntryService.deleteEntry(id, userId);

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .success(true)
                .message("Weight entry deleted successfully")
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    // ========== HELPER METHOD ==========

    private Long getUserIdFromAuth(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return user.getId();
    }
}
