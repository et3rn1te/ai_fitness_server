package org.example.ai_fitness_server.categories.mapper;

import org.example.ai_fitness_server.categories.dto.BodyPartDto;
import org.example.ai_fitness_server.categories.dto.CategoryDto;
import org.example.ai_fitness_server.categories.model.BodyPart;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BodyPartMapper {
    BodyPartDto toDto(BodyPart bodyPart);
    CategoryDto toCategoryDto(BodyPart bodyPart);
}
