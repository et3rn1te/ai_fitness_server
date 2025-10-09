package org.example.ai_fitness_server.exercises.service;

import jakarta.persistence.criteria.Join;
import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.categories.model.*;
import org.example.ai_fitness_server.core.exception.AppException;
import org.example.ai_fitness_server.core.exception.ErrorCode;
import org.example.ai_fitness_server.exercises.dto.ExerciseDetailResponse;
import org.example.ai_fitness_server.exercises.dto.ExerciseSummaryResponse;
import org.example.ai_fitness_server.exercises.mapper.ExerciseMapper;
import org.example.ai_fitness_server.exercises.model.*;
import org.example.ai_fitness_server.exercises.repository.ExerciseRepository;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;
    private final ExerciseMapper exerciseMapper;

    public List<ExerciseSummaryResponse> findAllExercisesSorted() {
        List<Exercise> exercises = exerciseRepository.findAll(Sort.by(Sort.Direction.ASC, "name"));
        return exercises.stream()
                .map(exerciseMapper::toExerciseSummaryResponse)
                .collect(Collectors.toList());
    }

    public ExerciseDetailResponse findExerciseById(Long id) {
        // 1. Fetch the raw Exercise entity from the database.
        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.EXERCISE_NOT_FOUND));

        // 2. Use the mapper to convert the entity into the API response DTO.
        return exerciseMapper.toExerciseDetailResponse(exercise);
    }

    public List<ExerciseSummaryResponse> searchExercises(String keyword,
                                                         List<Long> bodyPartIds,
                                                         List<ExerciseDifficulty> difficulties,
                                                         List<Long> typeIds,
                                                         List<Long> equipmentIds,
                                                         Character startsWith) {

        Specification<Exercise> spec = Specification.unrestricted();

        if (keyword != null && !keyword.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.or(
                            cb.like(cb.lower(root.get("name")), "%" + keyword.toLowerCase() + "%"),
                            cb.like(cb.lower(root.get("instructions")), "%" + keyword.toLowerCase() + "%")
                    )
            );
        }

        if (!CollectionUtils.isEmpty(typeIds)) {
            spec = spec.and((root, query, cb) -> {
                Join<Exercise, ExerciseType> join = root.join("type");
                return join.get("id").in(typeIds);
            });
        }
        if (!CollectionUtils.isEmpty(bodyPartIds)) {
            spec = spec.and((root, query, cb) -> {
                Join<Exercise, BodyPart> join = root.join("bodyPart");
                return join.get("id").in(bodyPartIds);
            });
        }
        if (!CollectionUtils.isEmpty(difficulties)) {
            spec = spec.and((root, query, cb) -> root.get("difficulty").in(difficulties));
        }
        if (!CollectionUtils.isEmpty(equipmentIds)) {
            spec = spec.and((root, query, cb) -> {
                Join<Exercise, Equipment> join = root.join("equipment");
                return join.get("id").in(equipmentIds);
            });
        }

        if (startsWith != null) {
            String prefix = startsWith.toString().toLowerCase() + "%";
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("name")), prefix));
        }

        // 1. Fetch the list of ENTITIES from the repository
        List<Exercise> exercises = exerciseRepository.findAll(spec);

        // 2. Use the mapper to convert the LIST of entities to a LIST of DTOs
        return exercises.stream()
                .map(exerciseMapper::toExerciseSummaryResponse) // Method reference for clean mapping
                .collect(Collectors.toList());
    }
}