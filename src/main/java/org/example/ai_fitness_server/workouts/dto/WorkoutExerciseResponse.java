package org.example.ai_fitness_server.workouts.dto;

import lombok.Builder;
import lombok.Data;
import org.example.ai_fitness_server.exercises.model.ExerciseUnit;

@Data
@Builder
public class WorkoutExerciseResponse {
    private Long exerciseId;
    private Integer order;
    private String instructions;
    private ExerciseUnit unit;
    private Integer value;
    private String exerciseTitle;
    private String exerciseAnimationUrl;
}
