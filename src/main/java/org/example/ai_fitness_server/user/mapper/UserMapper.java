package org.example.ai_fitness_server.user.mapper;

import org.example.ai_fitness_server.user.dto.UserDto;
import org.example.ai_fitness_server.user.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
}