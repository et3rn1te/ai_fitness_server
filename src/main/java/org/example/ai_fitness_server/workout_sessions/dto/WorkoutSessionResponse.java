package org.example.ai_fitness_server.workout_sessions.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkoutSessionResponse {
    private Long id;
    private Long workoutId;
    private String workoutName;
    private LocalDateTime completedAt;
    private Integer duration; // seconds
    private Integer caloriesBurned;
    private Integer exercisesCompleted;
    private LocalDateTime createdAt;
}