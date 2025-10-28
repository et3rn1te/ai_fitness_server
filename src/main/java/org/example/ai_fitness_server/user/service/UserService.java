package org.example.ai_fitness_server.user.service;

import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.core.exception.AppException;
import org.example.ai_fitness_server.core.exception.ErrorCode;
import org.example.ai_fitness_server.user.dto.*;
import org.example.ai_fitness_server.user.mapper.UserMapper;
import org.example.ai_fitness_server.user.model.User;
import org.example.ai_fitness_server.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final WeightEntryService weightEntryService;

    /**
     * Complete profile (onboarding flow)
     * Called after first login when profileCompleted = false
     */
    @Transactional
    public UserResponse completeProfile(Long userId, CompleteProfileRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        // Update profile fields
        user.setGender(request.getGender());
        user.setHeight(request.getHeight());
        user.setCurrentWeight(request.getWeight());
        user.setProfileCompleted(true); // Mark as completed

        User updated = userRepository.save(user);

        // Create initial weight entry
        weightEntryService.createOrUpdateEntry(userId,
                CreateWeightEntryRequest.builder()
                        .weight(request.getWeight())
                        .recordedDate(LocalDate.now())
                        .note("Initial weight")
                        .build()
        );

        return userMapper.toResponse(updated);
    }

    /**
     * Update profile (for existing users - edit profile page)
     */
    @Transactional
    public UserResponse updateProfile(Long userId, UpdateProfileRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        BigDecimal oldHeight = user.getHeight();

        // Update fields
        userMapper.updateUserFromRequest(request, user);
        User updated = userRepository.save(user);

        // Recalculate BMI if height changed
        if (oldHeight != null && !oldHeight.equals(request.getHeight())) {
            weightEntryService.recalculateAllBMI(userId, request.getHeight());
        }

        return userMapper.toResponse(updated);
    }

    /**
     * Get user profile
     */
    @Transactional(readOnly = true)
    public UserResponse getProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        return userMapper.toResponse(user);
    }
}