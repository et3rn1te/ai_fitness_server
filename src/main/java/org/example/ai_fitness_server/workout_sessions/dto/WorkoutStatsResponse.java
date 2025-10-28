package org.example.ai_fitness_server.workout_sessions.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkoutStatsResponse {
    private Long totalSessions;
    private Long totalDuration; // seconds
    private Long totalCalories;
    private Integer currentStreak; // days
    private Integer longestStreak; // days
    private FavoriteWorkoutDto favoriteWorkout;
    private Long sessionsThisWeek;
    private Long sessionsThisMonth;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class FavoriteWorkoutDto {
        private Long id;
        private String name;
        private Long count;
    }
}