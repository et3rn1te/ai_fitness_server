package org.example.ai_fitness_server.workouts.dto.custom;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;
import org.example.ai_fitness_server.workouts.model.WorkoutLevel;

import java.util.List;

@Data
@Builder
public class UpdateCustomWorkoutRequest {

    @NotBlank(message = "Workout name is required")
    @Size(max = 100, message = "Workout name must not exceed 100 characters")
    private String name;

    @NotNull(message = "Workout level is required")
    private WorkoutLevel level;

    @NotEmpty(message = "Workout must have at least one exercise")
    @Valid
    private List<CustomWorkoutExerciseRequest> exercises;
}
