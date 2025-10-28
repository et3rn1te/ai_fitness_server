// src/main/java/org/example/ai_fitness_server/workout_sessions/repository/WorkoutSessionRepository.java
package org.example.ai_fitness_server.workout_sessions.repository;

import org.example.ai_fitness_server.workout_sessions.model.WorkoutSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {

    // Find all sessions by user, ordered by completed_at DESC
    List<WorkoutSession> findByUserIdOrderByCompletedAtDesc(Long userId);

    // Find sessions within date range
    List<WorkoutSession> findByUserIdAndCompletedAtBetweenOrderByCompletedAtDesc(
            Long userId,
            LocalDateTime from,
            LocalDateTime to
    );

    // Find session by ID and userId (for authorization check)
    Optional<WorkoutSession> findByIdAndUserId(Long id, Long userId);

    // Count sessions from date
    @Query("SELECT COUNT(ws) FROM WorkoutSession ws " +
            "WHERE ws.userId = :userId " +
            "AND ws.completedAt >= :from")
    Long countSessionsSince(@Param("userId") Long userId,
                            @Param("from") LocalDateTime from);

    // Sum total duration from date
    @Query("SELECT COALESCE(SUM(ws.duration), 0) FROM WorkoutSession ws " +
            "WHERE ws.userId = :userId " +
            "AND ws.completedAt >= :from")
    Long sumDurationSince(@Param("userId") Long userId,
                          @Param("from") LocalDateTime from);

    // Sum total calories from date
    @Query("SELECT COALESCE(SUM(ws.caloriesBurned), 0) FROM WorkoutSession ws " +
            "WHERE ws.userId = :userId " +
            "AND ws.completedAt >= :from")
    Long sumCaloriesSince(@Param("userId") Long userId,
                          @Param("from") LocalDateTime from);

    // Find most frequent workout
    @Query(value = "SELECT workout_id, workout_name, COUNT(*) as count " +
            "FROM workout_sessions " +
            "WHERE user_id = :userId " +
            "AND completed_at >= :from " +
            "GROUP BY workout_id, workout_name " +
            "ORDER BY count DESC " +
            "LIMIT 1",
            nativeQuery = true)
    Object[] findMostFrequentWorkout(@Param("userId") Long userId,
                                     @Param("from") LocalDateTime from);

    // Get all sessions for user (for streak calculation)
    @Query("SELECT ws FROM WorkoutSession ws " +
            "WHERE ws.userId = :userId " +
            "ORDER BY ws.completedAt ASC")
    List<WorkoutSession> findAllByUserIdOrderByCompletedAtAsc(@Param("userId") Long userId);
}