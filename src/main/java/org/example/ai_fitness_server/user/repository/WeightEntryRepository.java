package org.example.ai_fitness_server.user.repository;

import org.example.ai_fitness_server.user.model.WeightEntry;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface WeightEntryRepository extends JpaRepository<WeightEntry, Long> {

    // ========== LAZY LOADING (Default) ==========

    List<WeightEntry> findByUser_IdAndRecordedDateBetweenOrderByRecordedDateDesc(
            Long userId, LocalDate from, LocalDate to);

    List<WeightEntry> findByUser_IdOrderByRecordedDateDesc(Long userId);

    Optional<WeightEntry> findFirstByUser_IdOrderByRecordedDateDesc(Long userId);

    boolean existsByUser_IdAndRecordedDate(Long userId, LocalDate recordedDate);

    Optional<WeightEntry> findByUser_IdAndRecordedDate(Long userId, LocalDate recordedDate);

    long countByUser_Id(Long userId);

    // ========== EAGER LOADING (When you need User data) ==========

    /**
     * Fetch weight entries with User data loaded
     * Use this ONLY when you need user information
     */
    @EntityGraph(attributePaths = {"user"})
    @Query("SELECT w FROM WeightEntry w WHERE w.user.id = :userId ORDER BY w.recordedDate DESC")
    List<WeightEntry> findByUser_IdWithUser(@Param("userId") Long userId);

    /**
     * Find by ID with User loaded
     */
    @EntityGraph(attributePaths = {"user"})
    Optional<WeightEntry> findWithUserById(Long id);
}