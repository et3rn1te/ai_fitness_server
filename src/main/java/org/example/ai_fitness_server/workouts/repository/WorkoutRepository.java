package org.example.ai_fitness_server.workouts.repository;

import org.example.ai_fitness_server.user.model.User;
import org.example.ai_fitness_server.workouts.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Long>, JpaSpecificationExecutor<Workout> {
    List<Workout> findByIsCustomTrueAndCreatedBy(User user);
}