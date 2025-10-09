package org.example.ai_fitness_server.categories.service;

import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.categories.dto.*;
import org.example.ai_fitness_server.categories.mapper.*;
import org.example.ai_fitness_server.categories.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {

    private final BodyPartRepository bodyPartRepository;
    private final WorkoutTypeRepository workoutTypeRepository;
    private final ExerciseTypeRepository exerciseTypeRepository;
    private final EquipmentRepository equipmentRepository;
    private final BodyPartMapper bodyPartMapper;
    private final WorkoutTypeMapper workoutTypeMapper;
    private final ExerciseTypeMapper exerciseTypeMapper;
    private final EquipmentMapper equipmentMapper;

    public List<BodyPartDto> findAllBodyParts() {
        return bodyPartRepository.findAll().stream()
                .map(bodyPartMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<CategoryDto> findAllWorkoutTypes() {
        return workoutTypeRepository.findAll().stream()
                .map(workoutTypeMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<CategoryDto> findAllExerciseTypes() {
        return exerciseTypeRepository.findAll().stream()
                .map(exerciseTypeMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<CategoryDto> findAllEquipments() {
        return equipmentRepository.findAll().stream()
                .map(equipmentMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<CategoryDto> findAllBodyPartsAsCategories() {
        return bodyPartRepository.findAll().stream()
                .map(bodyPartMapper::toCategoryDto)
                .collect(Collectors.toList());
    }
}
