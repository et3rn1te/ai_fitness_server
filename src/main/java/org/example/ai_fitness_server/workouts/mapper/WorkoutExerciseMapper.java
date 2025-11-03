package org.example.ai_fitness_server.workouts.mapper;

import org.example.ai_fitness_server.workouts.dto.WorkoutExerciseResponse;
import org.example.ai_fitness_server.workouts.model.WorkoutExercise;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface WorkoutExerciseMapper {

    @Mapping(source = "exercise.id", target = "exerciseId")
    @Mapping(source = "exercise.name", target = "exerciseTitle")
    @Mapping(source = "exercise.animationUrl", target = "exerciseAnimationUrl")
    @Mapping(source = "order", target = "order")
    @Mapping(source = "unit", target = "unit")
    @Mapping(source = "value", target = "value")

    @Mapping(target = "instructions",
            expression = "java(workoutExercise.getInstructions() != null ? workoutExercise.getInstructions() : workoutExercise.getExercise().getInstructions())")
    WorkoutExerciseResponse toWorkoutExerciseDto(WorkoutExercise workoutExercise);
}