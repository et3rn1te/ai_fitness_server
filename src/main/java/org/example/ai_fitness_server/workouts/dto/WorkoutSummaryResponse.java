package org.example.ai_fitness_server.workouts.dto;

import lombok.Builder;
import lombok.Data;
import org.example.ai_fitness_server.workouts.model.WorkoutLevel;

@Data
@Builder
public class WorkoutSummaryResponse {
    private Long id;
    private String imageUrl;
    private String title;
    private Integer duration;
    private Integer totalExercises;
    private WorkoutLevel level;
    private Boolean isCustom;
}

