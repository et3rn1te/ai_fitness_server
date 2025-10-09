package org.example.ai_fitness_server.core.api;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiError {
    private final int status;       // HTTP code
    private final String errorCode; // e.g. WORKOUT_001
    private final String message;   // user-friendly message
}
