package org.example.ai_fitness_server.auth.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
@Slf4j
public class TokenCleanupService {

    private final InvalidTokenRepository invalidTokenRepository;

    @Transactional
    @Scheduled(cron = "0 0 3 * * *") // Runs at 3:00 AM daily
    public void cleanupExpiredTokens() {
        log.info("Running scheduled job: Cleaning up expired invalidated tokens.");
        try {
            invalidTokenRepository.deleteAllByExpiryDateBefore(Instant.now());
            log.info("Expired token cleanup finished successfully.");
        } catch (Exception e) {
            log.error("Error during expired token cleanup: {}", e.getMessage(), e);
        }
    }
}
