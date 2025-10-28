package org.example.ai_fitness_server.workout_sessions.mapper;

import org.example.ai_fitness_server.workout_sessions.dto.CreateWorkoutSessionRequest;
import org.example.ai_fitness_server.workout_sessions.dto.WorkoutSessionResponse;
import org.example.ai_fitness_server.workout_sessions.model.WorkoutSession;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;
import java.util.List;

@Mapper(componentModel = "spring")
public interface WorkoutSessionMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "completedAt", expression = "java(getCompletedAt(request))")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    WorkoutSession toEntity(CreateWorkoutSessionRequest request);

    WorkoutSessionResponse toResponse(WorkoutSession entity);

    List<WorkoutSessionResponse> toResponseList(List<WorkoutSession> entities);

    // Helper method for completedAt
    default LocalDateTime getCompletedAt(CreateWorkoutSessionRequest request) {
        return request.getCompletedAt() != null
                ? request.getCompletedAt()
                : LocalDateTime.now();
    }
}