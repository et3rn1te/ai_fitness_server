package org.example.ai_fitness_server.core.api;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ApiResponse<T> {
    private final boolean success;
    private final T data;
    private final ApiError error;
    private final LocalDateTime timestamp;
}
