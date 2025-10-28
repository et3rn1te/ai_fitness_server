package org.example.ai_fitness_server.core.exception;

import org.springframework.http.HttpStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {

    // 🔑 Authentication & Authorization
    AUTH_INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "AUTH_001", "Invalid or expired authentication token."),
    AUTH_FORBIDDEN(HttpStatus.FORBIDDEN, "AUTH_002", "You do not have permission to access this resource."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "AUTH_003", "User not found."),
    EMAIL_ALREADY_EXISTS(HttpStatus.CONFLICT, "AUTH_004", "This email address is already in use."),
    INVALID_CREDENTIALS(HttpStatus.UNAUTHORIZED, "AUTH_005", "Invalid email or password."),
    OAUTH2_AUTHENTICATION_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "AUTH_006", "OAuth2 authentication failed."),

    // 🔑 Workout
    WORKOUT_NOT_FOUND(HttpStatus.NOT_FOUND, "WORKOUT_001", "Workout not found."),
    WORKOUT_ALREADY_EXISTS(HttpStatus.CONFLICT, "WORKOUT_002", "Workout with provided name already exists."),

    // 🔑 Workout Sessions (NEW) 👇
    SESSION_NOT_FOUND(HttpStatus.NOT_FOUND, "SESSION_001", "Workout session not found."),
    SESSION_CREATION_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "SESSION_002", "Failed to create workout session."),
    SESSION_DELETE_FORBIDDEN(HttpStatus.FORBIDDEN, "SESSION_003", "You can only delete your own workout sessions."),
    INVALID_STATS_PERIOD(HttpStatus.BAD_REQUEST, "SESSION_004", "Invalid statistics period. Use 'week', 'month', or 'all'."),

    // 🔑 Exercise
    EXERCISE_NOT_FOUND(HttpStatus.NOT_FOUND, "EXERCISE_001", "Exercise not found."),

    // 🔑 Validation
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "REQ_001", "Invalid request parameters."),
    MISSING_REQUIRED_FIELD(HttpStatus.BAD_REQUEST, "REQ_002", "Missing required field."),

    // 🔑 Server
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "SRV_001", "An unexpected error occurred. Please try again later.");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}