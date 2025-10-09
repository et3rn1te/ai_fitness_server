package org.example.ai_fitness_server.categories.mapper;

import org.example.ai_fitness_server.categories.dto.CategoryDto;
import org.example.ai_fitness_server.categories.model.ExerciseType;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExerciseTypeMapper {
    CategoryDto toDto(ExerciseType exerciseType);
}
