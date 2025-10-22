package org.example.ai_fitness_server.auth.repository;

import org.example.ai_fitness_server.auth.model.RefreshToken;
import org.example.ai_fitness_server.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    @Modifying
    int deleteByUser(User user);
}
