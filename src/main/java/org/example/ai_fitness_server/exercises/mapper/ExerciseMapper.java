package org.example.ai_fitness_server.exercises.mapper;

import org.example.ai_fitness_server.exercises.dto.*;
import org.example.ai_fitness_server.exercises.model.Exercise;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExerciseMapper {

    @Mapping(source = "name", target = "title")
    @Mapping(source = "bodyPart.name", target = "bodyPart")
    @Mapping(source = "type.name", target = "type")
    @Mapping(source = "equipment.name", target = "equipment")
    ExerciseDetailResponse toExerciseDetailResponse(Exercise exercise);

    @Mapping(source = "name", target = "title")
    @Mapping(source = "bodyPart.name", target = "bodyPart")
    ExerciseSummaryResponse toExerciseSummaryResponse(Exercise exercise);
}