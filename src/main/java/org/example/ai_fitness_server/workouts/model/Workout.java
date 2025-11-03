package org.example.ai_fitness_server.workouts.model;

import jakarta.persistence.*;
import lombok.*;
import org.example.ai_fitness_server.categories.model.BodyPart;
import org.example.ai_fitness_server.categories.model.WorkoutType;
import org.example.ai_fitness_server.user.model.User;

import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "workouts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Workout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String introduction;

    @Enumerated(EnumType.STRING)
    private WorkoutLevel level;

    @ManyToOne
    @JoinColumn(name = "body_part_id")
    private BodyPart bodyPart;

    @ManyToOne
    @JoinColumn(name = "workout_type_id")
    private WorkoutType workoutType;

    private Integer duration;

    private Boolean isCustom = false;

    private String imageUrl;

    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(
            mappedBy = "workout",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )

    @Builder.Default
    private List<WorkoutExercise> workoutExercises = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_user_id")
    private User createdBy;

    // Helper method
    public boolean isOwnedBy(String email) {
        return createdBy != null && createdBy.getEmail().equals(email);
    }
}