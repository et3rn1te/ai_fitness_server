package org.example.ai_fitness_server.exercises.dto;

import lombok.Builder;
import lombok.Data;
import org.example.ai_fitness_server.categories.model.ExerciseType;
import org.example.ai_fitness_server.exercises.model.ExerciseDifficulty;
import org.example.ai_fitness_server.exercises.model.ExerciseUnit;

@Data
@Builder
public class ExerciseDetailResponse {
    private Long id;
    private String title;
    private String animationUrl;
    private String instructions;
    private String bodyPart;
    private String equipment;
    private String type;
    private Integer defaultValue;
    private ExerciseUnit unit;
    private ExerciseDifficulty difficulty;
}

