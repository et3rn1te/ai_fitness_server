package org.example.ai_fitness_server.workout_sessions.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "workout_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkoutSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "workout_id", nullable = false)
    private Long workoutId;

    @Column(name = "workout_name", nullable = false, length = 255)
    private String workoutName;

    @Column(name = "completed_at", nullable = false)
    private LocalDateTime completedAt;

    @Column(nullable = false)
    private Integer duration; // seconds

    @Column(name = "calories_burned")
    private Integer caloriesBurned;

    @Column(name = "exercises_completed", nullable = false)
    private Integer exercisesCompleted;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}