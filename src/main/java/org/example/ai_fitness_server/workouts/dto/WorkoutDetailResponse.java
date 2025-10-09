package org.example.ai_fitness_server.workouts.dto;

import lombok.Builder;
import lombok.Data;
import org.example.ai_fitness_server.workouts.model.WorkoutExercise;
import org.example.ai_fitness_server.workouts.model.WorkoutLevel;

import java.util.List;

@Data
@Builder
public class WorkoutDetailResponse {
    private Long id;
    private String imageUrl;
    private String title;
    private String introduction;
    private Integer duration;
    private Integer totalExercises;
    private WorkoutLevel level;
    private List<WorkoutExerciseResponse> exerciseList;
}

