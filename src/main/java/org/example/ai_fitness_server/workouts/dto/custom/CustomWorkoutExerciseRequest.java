package org.example.ai_fitness_server.workouts.dto.custom;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;
import org.example.ai_fitness_server.exercises.model.ExerciseUnit;

@Data
@Builder
public class CustomWorkoutExerciseRequest {

    @NotNull(message = "Exercise ID is required")
    private Long exerciseId;

    @NotNull(message = "Exercise order is required")
    @Min(value = 0, message = "Order must be >= 0")
    private Integer order;

    private ExerciseUnit unit; // REPS, SECONDS, MINUTES, DISTANCE

    @Min(value = 1, message = "Value must be at least 1")
    private Integer value; // Number of reps/seconds

    @Size(max = 500, message = "Instructions must not exceed 500 characters")
    private String instructions; // Override default instructions (nullable)
}