package org.example.ai_fitness_server.exercises.dto;

import lombok.Builder;
import lombok.Data;
import org.example.ai_fitness_server.exercises.model.ExerciseUnit;

@Data
@Builder
public class ExerciseDetailResponse {
    private Long id;
    private String title;
    private String animationUrl;
    private String instructions;
    private String bodyPart;
    private ExerciseUnit unit;
    private Integer defaultValue;
}

