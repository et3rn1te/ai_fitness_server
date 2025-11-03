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
        Exercise squat = null;
        Exercise lunges = null;
        Exercise jumpingJacks = null;
        Exercise mountainClimbers = null;
        Exercise burpees = null;
        Exercise crunches = null;
        Exercise legRaises = null;
        Exercise pullup = null;
        Exercise dips = null;
        Exercise bicepCurls = null;
        Exercise tricepExtension = null;
        Exercise shoulderPress = null;
        Exercise lateralRaise = null;

        BodyPart chest = null;
        BodyPart abs = null;
        BodyPart fullBody = null;
        BodyPart legs = null;
        BodyPart shoulders = null;
        BodyPart arms = null;
        BodyPart back = null;

        WorkoutType buildMuscle = null;
        WorkoutType hiit = null;
        WorkoutType cardio = null;
        WorkoutType strength = null;
        WorkoutType flexibility = null;

        ExerciseType training = null;
        ExerciseType warmup = null;
        ExerciseType cooldown = null;

        Equipment noEquipment = null;
        Equipment dumbbells = null;
        Equipment pullupBar = null;
        Equipment resistanceBands = null;

        if (bodyPartRepository.count() == 0) {
            chest = bodyPartRepository.save(BodyPart.builder().name("Chest").build());
            abs = bodyPartRepository.save(BodyPart.builder().name("Abs").build());
            fullBody = bodyPartRepository.save(BodyPart.builder().name("Full Body").build());
            legs = bodyPartRepository.save(BodyPart.builder().name("Legs").build());
            shoulders = bodyPartRepository.save(BodyPart.builder().name("Shoulders").build());
            arms = bodyPartRepository.save(BodyPart.builder().name("Arms").build());
            back = bodyPartRepository.save(BodyPart.builder().name("Back").build());

            buildMuscle = workoutTypeRepository.save(WorkoutType.builder().name("Build Muscle").build());
            hiit = workoutTypeRepository.save(WorkoutType.builder().name("HIIT").build());
            cardio = workoutTypeRepository.save(WorkoutType.builder().name("Cardio").build());
            strength = workoutTypeRepository.save(WorkoutType.builder().name("Strength").build());
            flexibility = workoutTypeRepository.save(WorkoutType.builder().name("Flexibility").build());

            training = exerciseTypeRepository.save(ExerciseType.builder().name("Training").build());
            warmup = exerciseTypeRepository.save(ExerciseType.builder().name("Warmup").build());
            cooldown = exerciseTypeRepository.save(ExerciseType.builder().name("Cooldown").build());

            noEquipment = equipmentRepository.save(Equipment.builder().name("No Equipment").build());
            dumbbells = equipmentRepository.save(Equipment.builder().name("Dumbbells").build());
            pullupBar = equipmentRepository.save(Equipment.builder().name("Pull-up Bar").build());
            resistanceBands = equipmentRepository.save(Equipment.builder().name("Resistance Bands").build());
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

            squat = Exercise.builder()
                    .name("Squat")
                    .instructions("Lower body compound movement targeting quads, glutes, and hamstrings")
                    .bodyPart(legs)
                    .difficulty(ExerciseDifficulty.EASY)
                    .type(training)
                    .equipment(noEquipment)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(15)
                    .animationUrl(null)
                    .build();

            lunges = Exercise.builder()
                    .name("Lunges")
                    .instructions("Single leg exercise for balance and leg strength")
                    .bodyPart(legs)
                    .difficulty(ExerciseDifficulty.MEDIUM)
                    .type(training)
                    .equipment(noEquipment)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(12)
                    .animationUrl(null)
                    .build();

            jumpingJacks = Exercise.builder()
                    .name("Jumping Jacks")
                    .instructions("Full body cardio warmup exercise")
                    .bodyPart(fullBody)
                    .difficulty(ExerciseDifficulty.EASY)
                    .type(warmup)
                    .equipment(noEquipment)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(20)
                    .animationUrl(null)
                    .build();

            mountainClimbers = Exercise.builder()
                    .name("Mountain Climbers")
                    .instructions("Dynamic core and cardio exercise")
                    .bodyPart(fullBody)
                    .difficulty(ExerciseDifficulty.MEDIUM)
                    .type(training)
                    .equipment(noEquipment)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(20)
                    .animationUrl(null)
                    .build();

            burpees = Exercise.builder()
                    .name("Burpees")
                    .instructions("Full body explosive exercise combining squat, plank, and jump")
                    .bodyPart(fullBody)
                    .difficulty(ExerciseDifficulty.HARD)
                    .type(training)
                    .equipment(noEquipment)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(10)
                    .animationUrl(null)
                    .build();

            crunches = Exercise.builder()
                    .name("Crunches")
                    .instructions("Basic abdominal exercise targeting upper abs")
                    .bodyPart(abs)
                    .difficulty(ExerciseDifficulty.EASY)
                    .type(training)
                    .equipment(noEquipment)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(15)
                    .animationUrl(null)
                    .build();

            legRaises = Exercise.builder()
                    .name("Leg Raises")
                    .instructions("Lower ab exercise performed lying down")
                    .bodyPart(abs)
                    .difficulty(ExerciseDifficulty.MEDIUM)
                    .type(training)
                    .equipment(noEquipment)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(12)
                    .animationUrl(null)
                    .build();

            pullup = Exercise.builder()
                    .name("Pull Up")
                    .instructions("Upper body pulling exercise targeting back and biceps")
                    .bodyPart(back)
                    .difficulty(ExerciseDifficulty.HARD)
                    .type(training)
                    .equipment(pullupBar)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(5)
                    .animationUrl(null)
                    .build();

            dips = Exercise.builder()
                    .name("Dips")
                    .instructions("Bodyweight exercise for triceps and chest")
                    .bodyPart(arms)
                    .difficulty(ExerciseDifficulty.MEDIUM)
                    .type(training)
                    .equipment(noEquipment)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(10)
                    .animationUrl(null)
                    .build();

            bicepCurls = Exercise.builder()
                    .name("Bicep Curls")
                    .instructions("Isolation exercise for biceps using dumbbells")
                    .bodyPart(arms)
                    .difficulty(ExerciseDifficulty.EASY)
                    .type(training)
                    .equipment(dumbbells)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(12)
                    .animationUrl(null)
                    .build();

            tricepExtension = Exercise.builder()
                    .name("Tricep Extension")
                    .instructions("Overhead extension targeting triceps")
                    .bodyPart(arms)
                    .difficulty(ExerciseDifficulty.EASY)
                    .type(training)
                    .equipment(dumbbells)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(12)
                    .animationUrl(null)
                    .build();

            shoulderPress = Exercise.builder()
                    .name("Shoulder Press")
                    .instructions("Overhead pressing movement for shoulders")
                    .bodyPart(shoulders)
                    .difficulty(ExerciseDifficulty.MEDIUM)
                    .type(training)
                    .equipment(dumbbells)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(10)
                    .animationUrl(null)
                    .build();

            lateralRaise = Exercise.builder()
                    .name("Lateral Raise")
                    .instructions("Isolation exercise for side deltoids")
                    .bodyPart(shoulders)
                    .difficulty(ExerciseDifficulty.EASY)
                    .type(training)
                    .equipment(dumbbells)
                    .unit(ExerciseUnit.REPS)
                    .defaultValue(12)
                    .animationUrl(null)
                    .build();

            List<Exercise> savedExercises = exerciseRepository.saveAll(List.of(
                    pushup, plank, squat, lunges, jumpingJacks, mountainClimbers,
                    burpees, crunches, legRaises, pullup, dips, bicepCurls,
                    tricepExtension, shoulderPress, lateralRaise
            ));

            pushup = savedExercises.get(0);
            plank = savedExercises.get(1);
            squat = savedExercises.get(2);
            lunges = savedExercises.get(3);
            jumpingJacks = savedExercises.get(4);
            mountainClimbers = savedExercises.get(5);
            burpees = savedExercises.get(6);
            crunches = savedExercises.get(7);
            legRaises = savedExercises.get(8);
            pullup = savedExercises.get(9);
            dips = savedExercises.get(10);
            bicepCurls = savedExercises.get(11);
            tricepExtension = savedExercises.get(12);
            shoulderPress = savedExercises.get(13);
            lateralRaise = savedExercises.get(14);

            System.out.println("✅ Exercises initialized");
        }

        if (workoutRepository.count() == 0) {
            if (pushup == null) {
                pushup = exerciseRepository.findByName("Push Up");
                plank = exerciseRepository.findByName("Plank");
                squat = exerciseRepository.findByName("Squat");
                lunges = exerciseRepository.findByName("Lunges");
                jumpingJacks = exerciseRepository.findByName("Jumping Jacks");
                mountainClimbers = exerciseRepository.findByName("Mountain Climbers");
                burpees = exerciseRepository.findByName("Burpees");
                crunches = exerciseRepository.findByName("Crunches");
                legRaises = exerciseRepository.findByName("Leg Raises");
                pullup = exerciseRepository.findByName("Pull Up");
                dips = exerciseRepository.findByName("Dips");
                bicepCurls = exerciseRepository.findByName("Bicep Curls");
                tricepExtension = exerciseRepository.findByName("Tricep Extension");
                shoulderPress = exerciseRepository.findByName("Shoulder Press");
                lateralRaise = exerciseRepository.findByName("Lateral Raise");
            }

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
                    .unit(plank.getUnit())
                    .value(plank.getDefaultValue())
                    .build();

            WorkoutExercise absBurn_ex2 = WorkoutExercise.builder()
                    .workout(absBurn)
                    .exercise(crunches)
                    .order(2)
                    .unit(crunches.getUnit())
                    .value(crunches.getDefaultValue())
                    .build();

            WorkoutExercise absBurn_ex3 = WorkoutExercise.builder()
                    .workout(absBurn)
                    .exercise(legRaises)
                    .order(3)
                    .unit(legRaises.getUnit())
                    .value(legRaises.getDefaultValue())
                    .build();

            absBurn.getWorkoutExercises().addAll(List.of(absBurn_ex1, absBurn_ex2, absBurn_ex3));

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
                    .exercise(jumpingJacks)
                    .order(1)
                    .unit(jumpingJacks.getUnit())
                    .value(30)
                    .build();

            WorkoutExercise hiit_ex2 = WorkoutExercise.builder()
                    .workout(hiitQuick)
                    .exercise(burpees)
                    .order(2)
                    .unit(burpees.getUnit())
                    .value(15)
                    .build();

            WorkoutExercise hiit_ex3 = WorkoutExercise.builder()
                    .workout(hiitQuick)
                    .exercise(mountainClimbers)
                    .order(3)
                    .unit(mountainClimbers.getUnit())
                    .value(25)
                    .build();

            hiitQuick.getWorkoutExercises().addAll(List.of(hiit_ex1, hiit_ex2, hiit_ex3));

            Workout legDay = Workout.builder()
                    .name("Leg Day")
                    .introduction("Lower body strength and endurance")
                    .level(WorkoutLevel.INTERMEDIATE)
                    .workoutType(strength)
                    .bodyPart(legs)
                    .duration(12)
                    .isCustom(false)
                    .imageUrl(null)
                    .build();

            WorkoutExercise leg_ex1 = WorkoutExercise.builder()
                    .workout(legDay)
                    .exercise(squat)
                    .order(1)
                    .unit(squat.getUnit())
                    .value(20)
                    .build();

            WorkoutExercise leg_ex2 = WorkoutExercise.builder()
                    .workout(legDay)
                    .exercise(lunges)
                    .order(2)
                    .unit(lunges.getUnit())
                    .value(16)
                    .build();

            WorkoutExercise leg_ex3 = WorkoutExercise.builder()
                    .workout(legDay)
                    .exercise(squat)
                    .order(3)
                    .unit(squat.getUnit())
                    .value(15)
                    .build();

            legDay.getWorkoutExercises().addAll(List.of(leg_ex1, leg_ex2, leg_ex3));

            Workout upperBody = Workout.builder()
                    .name("Upper Body Blast")
                    .introduction("Complete upper body workout")
                    .level(WorkoutLevel.INTERMEDIATE)
                    .workoutType(buildMuscle)
                    .bodyPart(fullBody)
                    .duration(15)
                    .isCustom(false)
                    .imageUrl(null)
                    .build();

            WorkoutExercise upper_ex1 = WorkoutExercise.builder()
                    .workout(upperBody)
                    .exercise(pushup)
                    .order(1)
                    .unit(pushup.getUnit())
                    .value(15)
                    .build();

            WorkoutExercise upper_ex2 = WorkoutExercise.builder()
                    .workout(upperBody)
                    .exercise(dips)
                    .order(2)
                    .unit(dips.getUnit())
                    .value(12)
                    .build();

            WorkoutExercise upper_ex3 = WorkoutExercise.builder()
                    .workout(upperBody)
                    .exercise(pullup)
                    .order(3)
                    .unit(pullup.getUnit())
                    .value(8)
                    .build();

            upperBody.getWorkoutExercises().addAll(List.of(upper_ex1, upper_ex2, upper_ex3));

            Workout armWorkout = Workout.builder()
                    .name("Arm Sculptor")
                    .introduction("Biceps and triceps focus")
                    .level(WorkoutLevel.BEGINNER)
                    .workoutType(buildMuscle)
                    .bodyPart(arms)
                    .duration(10)
                    .isCustom(false)
                    .imageUrl(null)
                    .build();

            WorkoutExercise arm_ex1 = WorkoutExercise.builder()
                    .workout(armWorkout)
                    .exercise(bicepCurls)
                    .order(1)
                    .unit(bicepCurls.getUnit())
                    .value(15)
                    .build();

            WorkoutExercise arm_ex2 = WorkoutExercise.builder()
                    .workout(armWorkout)
                    .exercise(tricepExtension)
                    .order(2)
                    .unit(tricepExtension.getUnit())
                    .value(15)
                    .build();

            WorkoutExercise arm_ex3 = WorkoutExercise.builder()
                    .workout(armWorkout)
                    .exercise(dips)
                    .order(3)
                    .unit(dips.getUnit())
                    .value(10)
                    .build();

            armWorkout.getWorkoutExercises().addAll(List.of(arm_ex1, arm_ex2, arm_ex3));

            Workout shoulderWorkout = Workout.builder()
                    .name("Shoulder Shaper")
                    .introduction("Build strong and defined shoulders")
                    .level(WorkoutLevel.INTERMEDIATE)
                    .workoutType(buildMuscle)
                    .bodyPart(shoulders)
                    .duration(12)
                    .isCustom(false)
                    .imageUrl(null)
                    .build();

            WorkoutExercise shoulder_ex1 = WorkoutExercise.builder()
                    .workout(shoulderWorkout)
                    .exercise(shoulderPress)
                    .order(1)
                    .unit(shoulderPress.getUnit())
                    .value(12)
                    .build();

            WorkoutExercise shoulder_ex2 = WorkoutExercise.builder()
                    .workout(shoulderWorkout)
                    .exercise(lateralRaise)
                    .order(2)
                    .unit(lateralRaise.getUnit())
                    .value(15)
                    .build();

            WorkoutExercise shoulder_ex3 = WorkoutExercise.builder()
                    .workout(shoulderWorkout)
                    .exercise(pushup)
                    .order(3)
                    .unit(pushup.getUnit())
                    .value(12)
                    .build();

            shoulderWorkout.getWorkoutExercises().addAll(List.of(shoulder_ex1, shoulder_ex2, shoulder_ex3));

            Workout cardioBlast = Workout.builder()
                    .name("Cardio Blast")
                    .introduction("High energy cardio session")
                    .level(WorkoutLevel.ADVANCED)
                    .workoutType(cardio)
                    .bodyPart(fullBody)
                    .duration(20)
                    .isCustom(false)
                    .imageUrl(null)
                    .build();

            WorkoutExercise cardio_ex1 = WorkoutExercise.builder()
                    .workout(cardioBlast)
                    .exercise(jumpingJacks)
                    .order(1)
                    .unit(jumpingJacks.getUnit())
                    .value(40)
                    .build();

            WorkoutExercise cardio_ex2 = WorkoutExercise.builder()
                    .workout(cardioBlast)
                    .exercise(burpees)
                    .order(2)
                    .unit(burpees.getUnit())
                    .value(20)
                    .build();

            WorkoutExercise cardio_ex3 = WorkoutExercise.builder()
                    .workout(cardioBlast)
                    .exercise(mountainClimbers)
                    .order(3)
                    .unit(mountainClimbers.getUnit())
                    .value(30)
                    .build();

            WorkoutExercise cardio_ex4 = WorkoutExercise.builder()
                    .workout(cardioBlast)
                    .exercise(squat)
                    .order(4)
                    .unit(squat.getUnit())
                    .value(25)
                    .build();

            cardioBlast.getWorkoutExercises().addAll(List.of(cardio_ex1, cardio_ex2, cardio_ex3, cardio_ex4));

            Workout beginnerFullBody = Workout.builder()
                    .name("Beginner Full Body")
                    .introduction("Perfect starting point for fitness journey")
                    .level(WorkoutLevel.BEGINNER)
                    .workoutType(strength)
                    .bodyPart(fullBody)
                    .duration(15)
                    .isCustom(false)
                    .imageUrl(null)
                    .build();

            WorkoutExercise beginner_ex1 = WorkoutExercise.builder()
                    .workout(beginnerFullBody)
                    .exercise(jumpingJacks)
                    .order(1)
                    .unit(jumpingJacks.getUnit())
                    .value(15)
                    .build();

            WorkoutExercise beginner_ex2 = WorkoutExercise.builder()
                    .workout(beginnerFullBody)
                    .exercise(pushup)
                    .order(2)
                    .unit(pushup.getUnit())
                    .value(8)
                    .build();

            WorkoutExercise beginner_ex3 = WorkoutExercise.builder()
                    .workout(beginnerFullBody)
                    .exercise(squat)
                    .order(3)
                    .unit(squat.getUnit())
                    .value(12)
                    .build();

            WorkoutExercise beginner_ex4 = WorkoutExercise.builder()
                    .workout(beginnerFullBody)
                    .exercise(plank)
                    .order(4)
                    .unit(plank.getUnit())
                    .value(20)
                    .build();

            beginnerFullBody.getWorkoutExercises().addAll(List.of(beginner_ex1, beginner_ex2, beginner_ex3, beginner_ex4));

            workoutRepository.saveAll(List.of(
                    absBurn, hiitQuick, legDay, upperBody, armWorkout,
                    shoulderWorkout, cardioBlast, beginnerFullBody
            ));

            System.out.println("✅ Workouts and their exercises initialized");
        }
    }
}