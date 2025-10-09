package org.example.ai_fitness_server.categories.mapper;

import org.example.ai_fitness_server.categories.dto.CategoryDto;
import org.example.ai_fitness_server.categories.model.Equipment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EquipmentMapper {
     CategoryDto toDto(Equipment equipment);
}
