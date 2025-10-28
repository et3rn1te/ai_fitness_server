package org.example.ai_fitness_server.workout_sessions.service;

import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.example.ai_fitness_server.core.exception.AppException;
import org.example.ai_fitness_server.core.exception.ErrorCode;
import org.example.ai_fitness_server.workout_sessions.dto.*;
import org.example.ai_fitness_server.workout_sessions.mapper.WorkoutSessionMapper;
import org.example.ai_fitness_server.workout_sessions.model.WorkoutSession;
import org.example.ai_fitness_server.workout_sessions.repository.WorkoutSessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class WorkoutSessionServiceImpl implements WorkoutSessionService {

    private final WorkoutSessionRepository sessionRepository;
    private final WorkoutSessionMapper sessionMapper;

    @Override
    public WorkoutSessionResponse createSession(Long userId, CreateWorkoutSessionRequest request) {
        log.info("Creating workout session for user: {}", userId);

        try {
            WorkoutSession session = sessionMapper.toEntity(request);
            session.setUserId(userId);

            WorkoutSession savedSession = sessionRepository.save(session);

            log.info("Workout session created with ID: {}", savedSession.getId());
            return sessionMapper.toResponse(savedSession);

        } catch (Exception e) {
            log.error("Failed to create workout session for user: {}", userId, e);
            throw new AppException(ErrorCode.SESSION_CREATION_FAILED);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkoutSessionResponse> getUserSessions(Long userId, LocalDateTime from, LocalDateTime to) {
        log.info("Fetching sessions for user: {} from {} to {}", userId, from, to);

        List<WorkoutSession> sessions;

        if (from != null && to != null) {
            sessions = sessionRepository.findByUserIdAndCompletedAtBetweenOrderByCompletedAtDesc(
                    userId, from, to
            );
        } else {
            sessions = sessionRepository.findByUserIdOrderByCompletedAtDesc(userId);
        }

        log.info("Found {} sessions for user: {}", sessions.size(), userId);
        return sessionMapper.toResponseList(sessions);
    }

    @Override
    @Transactional(readOnly = true)
    public WorkoutStatsResponse getStats(Long userId, String period) {
        log.info("Calculating stats for user: {} period: {}", userId, period);

        // Validate period
        if (!List.of("week", "month", "all").contains(period.toLowerCase())) {
            throw new AppException(ErrorCode.INVALID_STATS_PERIOD);
        }

        LocalDateTime fromDate = getFromDateByPeriod(period);

        // Get all sessions for streak calculation
        List<WorkoutSession> allSessions = sessionRepository.findAllByUserIdOrderByCompletedAtAsc(userId);

        if (allSessions.isEmpty()) {
            log.info("No sessions found for user: {}", userId);
            return getEmptyStats();
        }

        // Calculate basic stats based on period
        Long totalSessions = sessionRepository.countSessionsSince(userId, fromDate);
        Long totalDuration = sessionRepository.sumDurationSince(userId, fromDate);
        Long totalCalories = sessionRepository.sumCaloriesSince(userId, fromDate);

        // Calculate streaks (always based on all sessions)
        Map<String, Integer> streaks = calculateStreaks(allSessions);

        // Get favorite workout
        WorkoutStatsResponse.FavoriteWorkoutDto favoriteWorkout = getFavoriteWorkout(userId, fromDate);

        // Count sessions this week and month
        LocalDateTime startOfWeek = LocalDate.now().atStartOfDay().minusDays(LocalDate.now().getDayOfWeek().getValue() - 1);
        LocalDateTime startOfMonth = LocalDate.now().withDayOfMonth(1).atStartOfDay();

        Long sessionsThisWeek = sessionRepository.countSessionsSince(userId, startOfWeek);
        Long sessionsThisMonth = sessionRepository.countSessionsSince(userId, startOfMonth);

        return WorkoutStatsResponse.builder()
                .totalSessions(totalSessions)
                .totalDuration(totalDuration)
                .totalCalories(totalCalories)
                .currentStreak(streaks.get("current"))
                .longestStreak(streaks.get("longest"))
                .favoriteWorkout(favoriteWorkout)
                .sessionsThisWeek(sessionsThisWeek)
                .sessionsThisMonth(sessionsThisMonth)
                .build();
    }

    @Override
    public void deleteSession(Long sessionId, Long userId) {
        log.info("Deleting session: {} for user: {}", sessionId, userId);

        WorkoutSession session = sessionRepository.findByIdAndUserId(sessionId, userId)
                .orElseThrow(() -> new AppException(ErrorCode.SESSION_NOT_FOUND));

        // Additional check (defensive programming)
        if (!session.getUserId().equals(userId)) {
            throw new AppException(ErrorCode.SESSION_DELETE_FORBIDDEN);
        }

        sessionRepository.delete(session);
        log.info("Session deleted successfully: {}", sessionId);
    }

    // ========== PRIVATE HELPER METHODS ==========

    private LocalDateTime getFromDateByPeriod(String period) {
        LocalDateTime now = LocalDateTime.now();

        return switch (period.toLowerCase()) {
            case "week" -> now.minusWeeks(1);
            case "month" -> now.minusMonths(1);
            case "all" -> LocalDateTime.of(2000, 1, 1, 0, 0); // Far past date
            default -> throw new AppException(ErrorCode.INVALID_STATS_PERIOD);
        };
    }

    private WorkoutStatsResponse.FavoriteWorkoutDto getFavoriteWorkout(Long userId, LocalDateTime fromDate) {
        Object[] result = sessionRepository.findMostFrequentWorkout(userId, fromDate);

        if (result == null || result.length < 3) {
            return null;
        }

        return WorkoutStatsResponse.FavoriteWorkoutDto.builder()
                .id(((Number) result[0]).longValue())
                .name((String) result[1])
                .count(((Number) result[2]).longValue())
                .build();
    }

    /**
     * Calculate current streak and longest streak
     * Streak = consecutive days with at least 1 workout
     */
    private Map<String, Integer> calculateStreaks(List<WorkoutSession> sessions) {
        if (sessions.isEmpty()) {
            return Map.of("current", 0, "longest", 0);
        }

        // Extract unique dates (ignore time)
        Set<LocalDate> uniqueDates = sessions.stream()
                .map(s -> s.getCompletedAt().toLocalDate())
                .collect(Collectors.toCollection(TreeSet::new)); // TreeSet keeps sorted order

        List<LocalDate> sortedDates = new ArrayList<>(uniqueDates);

        // Calculate current streak
        int currentStreak = calculateCurrentStreak(sortedDates);

        // Calculate longest streak
        int longestStreak = calculateLongestStreak(sortedDates);

        // Longest streak should at least be equal to current streak
        longestStreak = Math.max(longestStreak, currentStreak);

        return Map.of("current", currentStreak, "longest", longestStreak);
    }

    private int calculateCurrentStreak(List<LocalDate> sortedDates) {
        LocalDate today = LocalDate.now();
        LocalDate yesterday = today.minusDays(1);

        // Check if streak is still active (worked out today or yesterday)
        LocalDate lastWorkoutDate = sortedDates.get(sortedDates.size() - 1);

        if (!lastWorkoutDate.equals(today) && !lastWorkoutDate.equals(yesterday)) {
            return 0; // Streak broken
        }

        int streak = 1;

        // Count backwards from the last date
        for (int i = sortedDates.size() - 2; i >= 0; i--) {
            LocalDate current = sortedDates.get(i + 1);
            LocalDate previous = sortedDates.get(i);

            long daysBetween = ChronoUnit.DAYS.between(previous, current);

            if (daysBetween == 1) {
                streak++;
            } else {
                break; // Streak broken
            }
        }

        return streak;
    }

    private int calculateLongestStreak(List<LocalDate> sortedDates) {
        if (sortedDates.isEmpty()) {
            return 0;
        }

        int maxStreak = 1;
        int currentStreak = 1;

        for (int i = 1; i < sortedDates.size(); i++) {
            LocalDate current = sortedDates.get(i);
            LocalDate previous = sortedDates.get(i - 1);

            long daysBetween = ChronoUnit.DAYS.between(previous, current);

            if (daysBetween == 1) {
                currentStreak++;
                maxStreak = Math.max(maxStreak, currentStreak);
            } else {
                currentStreak = 1; // Reset streak
            }
        }

        return maxStreak;
    }

    private WorkoutStatsResponse getEmptyStats() {
        return WorkoutStatsResponse.builder()
                .totalSessions(0L)
                .totalDuration(0L)
                .totalCalories(0L)
                .currentStreak(0)
                .longestStreak(0)
                .favoriteWorkout(null)
                .sessionsThisWeek(0L)
                .sessionsThisMonth(0L)
                .build();
    }
}
