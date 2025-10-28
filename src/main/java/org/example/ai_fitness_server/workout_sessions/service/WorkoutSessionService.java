package org.example.ai_fitness_server.workout_sessions.service;


import org.example.ai_fitness_server.workout_sessions.dto.CreateWorkoutSessionRequest;
import org.example.ai_fitness_server.workout_sessions.dto.WorkoutSessionResponse;
import org.example.ai_fitness_server.workout_sessions.dto.WorkoutStatsResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface WorkoutSessionService {

    WorkoutSessionResponse createSession(Long userId, CreateWorkoutSessionRequest request);

    List<WorkoutSessionResponse> getUserSessions(Long userId, LocalDateTime from, LocalDateTime to);

    WorkoutStatsResponse getStats(Long userId, String period);

    void deleteSession(Long sessionId, Long userId);
}