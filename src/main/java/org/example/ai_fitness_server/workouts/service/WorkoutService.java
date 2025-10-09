package org.example.ai_fitness_server.workouts.service;

import jakarta.persistence.criteria.Join;
import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.categories.model.*;
import org.example.ai_fitness_server.core.exception.AppException;
import org.example.ai_fitness_server.core.exception.ErrorCode;
import org.example.ai_fitness_server.workouts.dto.WorkoutDetailResponse;
import org.example.ai_fitness_server.workouts.dto.WorkoutSummaryResponse;
import org.example.ai_fitness_server.workouts.mapper.WorkoutMapper;
import org.example.ai_fitness_server.workouts.model.*;
import org.example.ai_fitness_server.workouts.repository.WorkoutRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WorkoutService {

    private final WorkoutRepository workoutRepository;
    private final WorkoutMapper workoutMapper;

    public WorkoutDetailResponse findWorkoutById(Long id) {
        // 1. Fetch the raw Workout entity from the database.
        Workout workout = workoutRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.WORKOUT_NOT_FOUND));

        // 2. Use the mapper to convert the entity into the API response DTO.
        return workoutMapper.toWorkoutDetailResponse(workout);
    }

    public List<WorkoutSummaryResponse> searchWorkouts(String keyword,
                                                       Long bodyPartId,
                                                       Long workoutTypeId,
                                                       WorkoutLevel level,
                                                       DurationRange durationRange,
                                                       Boolean isCustom) {

        Specification<Workout> spec = Specification.unrestricted();

        if (keyword != null && !keyword.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.or(
                            cb.like(cb.lower(root.get("name")), "%" + keyword.toLowerCase() + "%"),
                            cb.like(cb.lower(root.get("introduction")), "%" + keyword.toLowerCase() + "%")
                    )
            );
        }

        if (bodyPartId != null) {
            spec = spec.and((root, query, cb) -> {
                Join<Workout, BodyPart> bodyPartJoin = root.join("bodyPart");
                return cb.equal(bodyPartJoin.get("id"), bodyPartId);
            });
        }

        if (workoutTypeId != null) {
            spec = spec.and((root, query, cb) -> {
                Join<Workout, WorkoutType> workoutTypeJoin = root.join("workoutType");
                return cb.equal(workoutTypeJoin.get("id"), workoutTypeId);
            });
        }

        if (level != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("level"), level));
        }

        if (durationRange != null) {
            switch (durationRange) {
                case LESS_THAN_4 -> spec = spec.and((root, query, cb) -> cb.lessThan(root.get("duration"), 4));
                case BETWEEN_5_AND_7 -> spec = spec.and((root, query, cb) -> cb.between(root.get("duration"), 5, 7));
                case BETWEEN_8_AND_10 -> spec = spec.and((root, query, cb) -> cb.between(root.get("duration"), 8, 10));
                case GREATER_THAN_10 -> spec = spec.and((root, query, cb) -> cb.greaterThan(root.get("duration"), 10));
            }
        }

        if (isCustom != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("isCustom"), isCustom));
        }

        // 1. Fetch the list of ENTITIES from the repository
        List<Workout> workouts = workoutRepository.findAll(spec);

        // 2. Use the mapper to convert the LIST of entities to a LIST of DTOs
        return workouts.stream()
                .map(workoutMapper::toWorkoutSummaryResponse) // Method reference for clean mapping
                .collect(Collectors.toList());
    }
}