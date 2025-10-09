package org.example.ai_fitness_server.exercises.model;

import jakarta.persistence.*;
import lombok.*;
import org.example.ai_fitness_server.categories.model.*;

@Entity
@Table(name = "exercises")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Exercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String instructions;

    @ManyToOne
    @JoinColumn(name = "body_part_id")
    private BodyPart bodyPart;

    @ManyToOne
    @JoinColumn(name = "exercise_type_id")
    private ExerciseType type;

    @Enumerated(EnumType.STRING)
    private ExerciseDifficulty difficulty;

    @ManyToOne
    @JoinColumn(name = "equipment_id")
    private Equipment equipment;

    @Enumerated(EnumType.STRING)
    private ExerciseUnit unit; // REPS or SECONDS

    private Integer defaultValue;

    private String animationUrl;
}
