package org.example.ai_fitness_server.workouts.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WorkoutCardResponse {
    private Long id;
    private String imageUrl;
    private String title;
}
