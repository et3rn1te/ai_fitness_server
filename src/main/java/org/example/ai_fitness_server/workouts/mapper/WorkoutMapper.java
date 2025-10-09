package org.example.ai_fitness_server.workouts.mapper;

import org.example.ai_fitness_server.workouts.dto.*;
import org.example.ai_fitness_server.workouts.model.Workout;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",
        uses = {WorkoutExerciseMapper.class})
public interface WorkoutMapper {

    @Mapping(source = "name", target = "title")
    @Mapping(target = "totalExercises", expression = "java(workout.getWorkoutExercises() != null ? workout.getWorkoutExercises().size() : 0)")
    @Mapping(source = "workoutExercises", target = "exerciseList")
    WorkoutDetailResponse toWorkoutDetailResponse(Workout workout);

    @Mapping(source = "name", target = "title")
    @Mapping(target = "totalExercises", expression = "java(workout.getWorkoutExercises() != null ? workout.getWorkoutExercises().size() : 0)")
    WorkoutSummaryResponse toWorkoutSummaryResponse(Workout workout);

    @Mapping(source = "name", target = "title")
    WorkoutCardResponse toWorkoutCardResponse(Workout workout);
}
