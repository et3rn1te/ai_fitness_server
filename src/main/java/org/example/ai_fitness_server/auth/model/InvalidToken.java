package org.example.ai_fitness_server.auth.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "invalid_tokens")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InvalidToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 1024)
    private String token;

    @Column(nullable = false)
    private Instant expiryDate; // The exact expiration time of the token
}
