package org.example.ai_fitness_server.workouts.service;

import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.core.exception.*;
import org.example.ai_fitness_server.exercises.model.Exercise;
import org.example.ai_fitness_server.exercises.repository.ExerciseRepository;
import org.example.ai_fitness_server.user.model.User;
import org.example.ai_fitness_server.user.repository.UserRepository;
import org.example.ai_fitness_server.workouts.dto.*;
import org.example.ai_fitness_server.workouts.dto.custom.*;
import org.example.ai_fitness_server.workouts.mapper.WorkoutMapper;
import org.example.ai_fitness_server.workouts.model.*;
import org.example.ai_fitness_server.workouts.repository.WorkoutRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomWorkoutService {

    private final WorkoutRepository workoutRepository;
    private final ExerciseRepository exerciseRepository;
    private final UserRepository userRepository;
    private final WorkoutMapper workoutMapper;

    /**
     * Create a new custom workout for the authenticated user
     */
    @Transactional
    public WorkoutDetailResponse createCustomWorkout(CreateCustomWorkoutRequest request, String userEmail) {
        // 1. Find user
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        // 2. Validate request
        validateCustomWorkoutRequest(request.getExercises());

        // 3. Create workout entity
        Workout workout = Workout.builder()
                .name(request.getName())
                .isCustom(true)
                .createdBy(user)
                .build();

        // 4. Add exercises
        for (CustomWorkoutExerciseRequest exerciseReq : request.getExercises()) {
            Exercise exercise = exerciseRepository.findById(exerciseReq.getExerciseId())
                    .orElseThrow(() -> new AppException(ErrorCode.EXERCISE_NOT_FOUND));

            // Validate exercise data
            validateExerciseData(exerciseReq);

            WorkoutExercise workoutExercise = WorkoutExercise.builder()
                    .workout(workout)
                    .exercise(exercise)
                    .order(exerciseReq.getOrder())
                    .unit(exerciseReq.getUnit())
                    .value(exerciseReq.getValue())
                    .instructions(exerciseReq.getInstructions())
                    .build();

            workout.getWorkoutExercises().add(workoutExercise);
        }

        // 5. Calculate duration (simple estimation)
        int totalDuration = calculateWorkoutDuration(workout);
        workout.setDuration(totalDuration);

        // 6. Save
        Workout savedWorkout = workoutRepository.save(workout);

        // 7. Map to response
        return workoutMapper.toWorkoutDetailResponse(savedWorkout);
    }

    /**
     * Update an existing custom workout
     */
    @Transactional
    public WorkoutDetailResponse updateCustomWorkout(Long workoutId, UpdateCustomWorkoutRequest request, String userEmail) {
        // 1. Find workout
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new AppException(ErrorCode.WORKOUT_NOT_FOUND));

        // 2. Check if it's a custom workout
        if (!workout.getIsCustom()) {
            throw new AppException(ErrorCode.CANNOT_EDIT_DEFAULT_WORKOUT);
        }

        // 3. Check ownership
        if (!workout.isOwnedBy(userEmail)) {
            throw new AppException(ErrorCode.WORKOUT_NOT_OWNED_BY_USER);
        }

        // 4. Validate request
        validateCustomWorkoutRequest(request.getExercises());

        // 5. Update basic fields
        workout.setName(request.getName());

        // 6. Clear old exercises and add new ones
        workout.getWorkoutExercises().clear();

        for (CustomWorkoutExerciseRequest exerciseReq : request.getExercises()) {
            Exercise exercise = exerciseRepository.findById(exerciseReq.getExerciseId())
                    .orElseThrow(() -> new AppException(ErrorCode.EXERCISE_NOT_FOUND));

            // Validate exercise data
            validateExerciseData(exerciseReq);

            WorkoutExercise workoutExercise = WorkoutExercise.builder()
                    .workout(workout)
                    .exercise(exercise)
                    .order(exerciseReq.getOrder())
                    .unit(exerciseReq.getUnit())
                    .value(exerciseReq.getValue())
                    .instructions(exerciseReq.getInstructions())
                    .build();

            workout.getWorkoutExercises().add(workoutExercise);
        }

        // 7. Recalculate duration
        int totalDuration = calculateWorkoutDuration(workout);
        workout.setDuration(totalDuration);

        // 8. Save
        Workout updatedWorkout = workoutRepository.save(workout);

        // 9. Map to response
        return workoutMapper.toWorkoutDetailResponse(updatedWorkout);
    }

    /**
     * Delete a custom workout
     */
    @Transactional
    public void deleteCustomWorkout(Long workoutId, String userEmail) {
        // 1. Find workout
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new AppException(ErrorCode.WORKOUT_NOT_FOUND));

        // 2. Check if it's a custom workout
        if (!workout.getIsCustom()) {
            throw new AppException(ErrorCode.CANNOT_DELETE_DEFAULT_WORKOUT);
        }

        // 3. Check ownership
        if (!workout.isOwnedBy(userEmail)) {
            throw new AppException(ErrorCode.WORKOUT_NOT_OWNED_BY_USER);
        }

        // 4. Delete (cascade will remove workout_exercises)
        workoutRepository.delete(workout);
    }

    /**
     * Get all custom workouts created by the authenticated user
     */
    @Transactional(readOnly = true)
    public List<WorkoutSummaryResponse> getMyCustomWorkouts(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        List<Workout> customWorkouts = workoutRepository.findAll()
                .stream()
                .filter(w -> w.getIsCustom() && w.isOwnedBy(userEmail))
                .collect(Collectors.toList());

        return customWorkouts.stream()
                .map(workoutMapper::toWorkoutSummaryResponse)
                .collect(Collectors.toList());
    }

    /**
     * Validate custom workout request
     */
    private void validateCustomWorkoutRequest(List<CustomWorkoutExerciseRequest> exercises) {
        if (exercises == null || exercises.isEmpty()) {
            throw new AppException(ErrorCode.WORKOUT_MUST_HAVE_EXERCISES);
        }

        // Check for duplicate orders
        Set<Integer> orders = new HashSet<>();
        for (CustomWorkoutExerciseRequest exercise : exercises) {
            if (!orders.add(exercise.getOrder())) {
                throw new AppException(ErrorCode.WORKOUT_DUPLICATE_ORDER);
            }
        }

        // Check if orders are sequential starting from 0
        List<Integer> sortedOrders = new ArrayList<>(orders);
        Collections.sort(sortedOrders);

        for (int i = 0; i < sortedOrders.size(); i++) {
            if (sortedOrders.get(i) != i + 1) {
                throw new AppException(ErrorCode.WORKOUT_INVALID_ORDER);
            }
        }
    }

    /**
     * Validate individual exercise data
     */
    private void validateExerciseData(CustomWorkoutExerciseRequest exercise) {
        if (exercise.getOrder() == null) {
            throw new AppException(ErrorCode.EXERCISE_ORDER_REQUIRED);
        }

        if (exercise.getUnit() == null) {
            throw new AppException(ErrorCode.EXERCISE_UNIT_REQUIRED);
        }

        if (exercise.getValue() == null) {
            throw new AppException(ErrorCode.EXERCISE_VALUE_REQUIRED);
        }

        if (exercise.getValue() != null && exercise.getValue() <= 0) {
            throw new AppException(ErrorCode.EXERCISE_INVALID_VALUE);
        }
    }

    /**
     * Calculate total workout duration (simple estimation)
     * Formula: Sum of (value in seconds) + rest time between exercises
     */
    private int calculateWorkoutDuration(Workout workout) {
        int totalSeconds = 0;
        int restTimeBetweenExercises = 30; // 30 seconds rest between exercises

        for (WorkoutExercise we : workout.getWorkoutExercises()) {
            if (we.getValue() == null) continue;

            switch (we.getUnit()) {
                case SECONDS:
                    totalSeconds += we.getValue();
                    break;
                case REPS:
                    // Estimate: 3 seconds per rep
                    totalSeconds += we.getValue() * 3;
                    break;
            }
        }

        // Add rest time between exercises
        int exerciseCount = workout.getWorkoutExercises().size();
        if (exerciseCount > 1) {
            totalSeconds += (exerciseCount - 1) * restTimeBetweenExercises;
        }

        // Convert to minutes (round up)
        return (int) Math.ceil(totalSeconds / 60.0);
    }
}