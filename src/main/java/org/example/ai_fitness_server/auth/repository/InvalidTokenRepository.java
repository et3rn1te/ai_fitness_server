package org.example.ai_fitness_server.auth.repository;

import org.example.ai_fitness_server.auth.model.InvalidToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;

@Repository
public interface InvalidTokenRepository extends JpaRepository<InvalidToken, Long> {
    boolean existsByToken(String token);
    void deleteAllByExpiryDateBefore(Instant now);
}
