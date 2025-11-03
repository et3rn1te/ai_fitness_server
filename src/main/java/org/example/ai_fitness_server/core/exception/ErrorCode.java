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
    WORKOUT_NOT_CUSTOM(HttpStatus.BAD_REQUEST, "WORKOUT_003", "This is not a custom workout."),
    WORKOUT_NOT_OWNED_BY_USER(HttpStatus.FORBIDDEN, "WORKOUT_004", "You can only modify your own custom workouts."),
    WORKOUT_NAME_REQUIRED(HttpStatus.BAD_REQUEST, "WORKOUT_005", "Workout name is required."),
    WORKOUT_MUST_HAVE_EXERCISES(HttpStatus.BAD_REQUEST, "WORKOUT_006", "Workout must have at least one exercise."),
    WORKOUT_DUPLICATE_ORDER(HttpStatus.BAD_REQUEST, "WORKOUT_007", "Duplicate exercise order detected."),
    WORKOUT_INVALID_ORDER(HttpStatus.BAD_REQUEST, "WORKOUT_008", "Exercise order must start from 0 and be sequential."),
    CANNOT_EDIT_DEFAULT_WORKOUT(HttpStatus.FORBIDDEN, "WORKOUT_009", "Cannot edit default workout. Only custom workouts can be edited."),
    CANNOT_DELETE_DEFAULT_WORKOUT(HttpStatus.FORBIDDEN, "WORKOUT_010", "Cannot delete default workout. Only custom workouts can be deleted."),

    // 🔑 Workout Sessions
    SESSION_NOT_FOUND(HttpStatus.NOT_FOUND, "SESSION_001", "Workout session not found."),
    SESSION_CREATION_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "SESSION_002", "Failed to create workout session."),
    SESSION_DELETE_FORBIDDEN(HttpStatus.FORBIDDEN, "SESSION_003", "You can only delete your own workout sessions."),
    INVALID_STATS_PERIOD(HttpStatus.BAD_REQUEST, "SESSION_004", "Invalid statistics period. Use 'week', 'month', or 'all'."),

    // 🔑 Weight Entries
    WEIGHT_ENTRY_NOT_FOUND(HttpStatus.NOT_FOUND, "WEIGHT_001", "Weight entry not found."),
    WEIGHT_ENTRY_DELETE_FORBIDDEN(HttpStatus.FORBIDDEN, "WEIGHT_002", "You can only delete your own weight entries."),
    HEIGHT_NOT_SET(HttpStatus.BAD_REQUEST, "WEIGHT_003", "Please complete your profile setup before tracking weight."),
    INVALID_WEIGHT_VALUE(HttpStatus.BAD_REQUEST, "WEIGHT_004", "Weight must be between 20 and 500 kg."),
    INVALID_HEIGHT_VALUE(HttpStatus.BAD_REQUEST, "WEIGHT_005", "Height must be between 50 and 300 cm."),
    FUTURE_DATE_NOT_ALLOWED(HttpStatus.BAD_REQUEST, "WEIGHT_006", "Recorded date cannot be in the future."),
    INVALID_CHART_PERIOD(HttpStatus.BAD_REQUEST, "WEIGHT_007", "Invalid chart period. Use '1w', '1m', '3m', '1y', or 'all'."),

    // 🔑 Exercise
    EXERCISE_NOT_FOUND(HttpStatus.NOT_FOUND, "EXERCISE_001", "Exercise not found."),
    EXERCISE_INVALID_VALUE(HttpStatus.BAD_REQUEST, "EXERCISE_002", "Exercise value must be greater than 0."),
    EXERCISE_UNIT_REQUIRED(HttpStatus.BAD_REQUEST, "EXERCISE_003", "Exercise unit is required."),
    EXERCISE_VALUE_REQUIRED(HttpStatus.BAD_REQUEST, "EXERCISE_004", "Exercise value is required."),
    EXERCISE_ORDER_REQUIRED(HttpStatus.BAD_REQUEST, "EXERCISE_005", "Exercise order is required."),

    // 🔑 Validation
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "REQ_001", "Invalid request parameters."),
    MISSING_REQUIRED_FIELD(HttpStatus.BAD_REQUEST, "REQ_002", "Missing required field."),

    // 🔑 Server
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "SRV_001", "An unexpected error occurred. Please try again later.");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}