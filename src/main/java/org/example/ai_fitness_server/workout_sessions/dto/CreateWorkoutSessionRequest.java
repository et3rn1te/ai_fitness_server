package org.example.ai_fitness_server.workout_sessions.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateWorkoutSessionRequest {

    @NotNull(message = "Workout ID is required")
    private Long workoutId;

    @NotBlank(message = "Workout name is required")
    private String workoutName;

    private LocalDateTime completedAt; // Optional, defaults to now

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 second")
    private Integer duration; // seconds

    @Min(value = 0, message = "Calories cannot be negative")
    private Integer caloriesBurned;

    @NotNull(message = "Exercises completed count is required")
    @Min(value = 1, message = "Must complete at least 1 exercise")
    private Integer exercisesCompleted;
}
