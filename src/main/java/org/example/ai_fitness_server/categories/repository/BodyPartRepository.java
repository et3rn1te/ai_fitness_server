package org.example.ai_fitness_server.categories.repository;

import org.example.ai_fitness_server.categories.model.BodyPart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BodyPartRepository extends JpaRepository<BodyPart,Long> {
}
