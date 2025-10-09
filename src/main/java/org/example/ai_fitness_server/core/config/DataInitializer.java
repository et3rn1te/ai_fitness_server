package org.example.ai_fitness_server.core.config;

import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.categories.repository.BodyPartRepository;
import org.example.ai_fitness_server.categories.repository.EquipmentRepository;
import org.example.ai_fitness_server.categories.repository.ExerciseTypeRepository;
import org.example.ai_fitness_server.categories.repository.WorkoutTypeRepository;
import org.example.ai_fitness_server.workouts.model.*;
import org.example.ai_fitness_server.exercises.model.*;
import org.example.ai_fitness_server.categories.model.*;
import org.example.ai_fitness_server.exercises.repository.ExerciseRepository;
import org.example.ai_fitness_server.workouts.repository.WorkoutRepository;
import org.springframework.boot.CommandLineRunner;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final WorkoutRepository workoutRepository;
    private final ExerciseRepository exerciseRepository;
    private final BodyPartRepository bodyPartRepository;
    private final WorkoutTypeRepository workoutTypeRepository;
    private final ExerciseTypeRepository exerciseTypeRepository;
    private final EquipmentRepository equipmentRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        Exercise pushup = null;
        Exercise plank = null;

        BodyPart chest = null;
        BodyPart abs = null;
        BodyPart fullBody = null;

        WorkoutType buildMuscle = null;
        WorkoutType hiit = null;

        ExerciseType training = null;
        Equipment noEquipment = null;

        if (bodyPartRepository.count() == 0) {
            chest = bodyPartRepository.save(BodyPart.builder().name("Chest").build());
            abs = bodyPartRepository.save(BodyPart.builder().name("Abs").build());
            fullBody = bodyPartRepository.save(BodyPart.builder().name("Full Body").build());

            buildMuscle = workoutTypeRepository.save(WorkoutType.builder().name("Build Muscle").build());
            hiit = workoutTypeRepository.save(WorkoutType.builder().name("HIIT").build());

            training = exerciseTypeRepository.save(ExerciseType.builder().name("Training").build());

            noEquipment = equipmentRepository.save(Equipment.builder().name("No Equipment").build());

        }

        if (exerciseRepository.count() == 0) {
            pushup = Exercise.builder()
                    .name("Push Up")
                    .instructions("A bodyweight exercise targeting chest and arms")
                    .bodyPart(chest)
                    .difficulty(ExerciseDifficulty.EASY)
                    .type(training)
                    .equipment(noEquipment)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(10)
                    .animationUrl(null)
                    .build();

            plank = Exercise.builder()
                    .name("Plank")
                    .instructions("Core stability exercise")
                    .bodyPart(abs)
                    .difficulty(ExerciseDifficulty.EASY)
                    .type(training)
                    .equipment(noEquipment)
                    .unit(ExerciseUnit.SECONDS)
                    .defaultValue(30)
                    .animationUrl(null)
                    .build();

            // Save and re-assign to get the managed entities with IDs
            List<Exercise> savedExercises = exerciseRepository.saveAll(List.of(pushup, plank));
            pushup = savedExercises.get(0);
            plank = savedExercises.get(1);
            System.out.println("✅ Exercises initialized");
        }

        if (workoutRepository.count() == 0) {
            // If exercises were already in the DB, fetch them
            if (pushup == null || plank == null) {
                pushup = exerciseRepository.findByName("Push Up");
                plank = exerciseRepository.findByName("Plank");
            }

            // --- Workout 1: Abs Burner ---
            Workout absBurn = Workout.builder()
                    .name("Abs Burner")
                    .introduction("Core-focused beginner routine")
                    .level(WorkoutLevel.BEGINNER)
                    .workoutType(buildMuscle)
                    .bodyPart(abs)
                    .duration(5)
                    .isCustom(false)
                    .imageUrl(null)
                    .build();

            WorkoutExercise absBurn_ex1 = WorkoutExercise.builder()
                    .workout(absBurn)
                    .exercise(plank)
                    .order(1)
                    .unit(plank.getUnit()) // Manually copy the unit
                    .value(plank.getDefaultValue()) // Manually copy the value
                    .build();

            WorkoutExercise absBurn_ex2 = WorkoutExercise.builder()
                    .workout(absBurn)
                    .exercise(pushup)
                    .order(2)
                    .unit(pushup.getUnit()) // Manually copy the unit
                    .value(pushup.getDefaultValue()) // Manually copy the value
                    .build();

            absBurn.getWorkoutExercises().addAll(List.of(absBurn_ex1, absBurn_ex2));


            // --- Workout 2: Quick HIIT ---
            Workout hiitQuick = Workout.builder()
                    .name("Quick HIIT")
                    .introduction("Full body high intensity")
                    .level(WorkoutLevel.INTERMEDIATE)
                    .workoutType(hiit)
                    .bodyPart(fullBody)
                    .duration(8)
                    .isCustom(false)
                    .imageUrl(null)
                    .build();

            WorkoutExercise hiit_ex1 = WorkoutExercise.builder()
                    .workout(hiitQuick)
                    .exercise(pushup)
                    .order(1)
                    .unit(pushup.getUnit())
                    .value(15) // Custom value, not default
                    .build();

            WorkoutExercise hiit_ex2 = WorkoutExercise.builder()
                    .workout(hiitQuick)
                    .exercise(plank)
                    .order(2)
                    .unit(plank.getUnit())
                    .value(45) // Custom value, not default
                    .build();

            hiitQuick.getWorkoutExercises().addAll(List.of(hiit_ex1, hiit_ex2));

            // Save both workouts. Cascade will save their WorkoutExercise links.
            workoutRepository.saveAll(List.of(absBurn, hiitQuick));
            System.out.println("✅ Workouts and their exercises initialized");
        }
    }
}

