package org.example.ai_fitness_server.workouts.model;

import jakarta.persistence.*;
import lombok.*;
import org.example.ai_fitness_server.exercises.model.Exercise;
import org.example.ai_fitness_server.exercises.model.ExerciseUnit;

@Entity
@Table(name = "workout_exercises")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkoutExercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "workout_id", nullable = false)
    private Workout workout;

    @ManyToOne
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    @Column(name = "exercise_order")
    private Integer order;

    @Enumerated(EnumType.STRING)
    private ExerciseUnit unit; // e.g., REPS or SECONDS

    private Integer value; // The count for reps or seconds

    @Column(columnDefinition = "TEXT")
    private String instructions;
}

