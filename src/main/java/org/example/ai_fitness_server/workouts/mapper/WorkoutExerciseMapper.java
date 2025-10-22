package org.example.ai_fitness_server.workouts.mapper;

import org.example.ai_fitness_server.workouts.dto.WorkoutExerciseResponse;
import org.example.ai_fitness_server.workouts.model.WorkoutExercise;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface WorkoutExerciseMapper {

    @Mapping(source = "exercise.id", target = "exerciseId")
    @Mapping(source = "exercise.name", target = "exerciseTitle")
    @Mapping(source = "exercise.instructions", target = "instructions")
    @Mapping(source = "exercise.animationUrl", target = "exerciseAnimationUrl")
    WorkoutExerciseResponse toWorkoutExerciseDto(WorkoutExercise workoutExercise);
}
