package org.example.ai_fitness_server.core.exception;

import lombok.extern.slf4j.Slf4j;
import org.example.ai_fitness_server.core.api.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Object>> handleAppException(AppException ex) {
        ErrorCode errorCode = ex.getErrorCode();
        log.warn("AppException occurred: {}", errorCode.getMessage(), ex);

        ApiResponse.ErrorResponse errorResponse = ApiResponse.ErrorResponse.builder()
                .code(errorCode.getCode())
                .message(errorCode.getMessage())
                .build();

        ApiResponse<Object> apiResponse = ApiResponse.builder()
                .success(false)
                .error(errorResponse)
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(apiResponse, errorCode.getHttpStatus());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        log.warn("Validation failed: {}", errors, ex);

        ApiResponse.ErrorResponse errorResponse = ApiResponse.ErrorResponse.builder()
                .code(ErrorCode.INVALID_REQUEST.getCode())
                .message("Validation failed. Check 'details' for more information.")
                .details(errors)
                .build();

        ApiResponse<Object> apiResponse = ApiResponse.builder()
                .success(false)
                .error(errorResponse)
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Object>> handleAuthenticationException(AuthenticationException ex) {
        log.warn("Authentication failed: {}", ex.getMessage(), ex);

        ErrorCode errorCode = ErrorCode.INVALID_CREDENTIALS;
        ApiResponse.ErrorResponse errorResponse = ApiResponse.ErrorResponse.builder()
                .code(errorCode.getCode())
                .message(errorCode.getMessage()) // Use our custom message
                .build();

        ApiResponse<Object> apiResponse = ApiResponse.builder()
                .success(false)
                .error(errorResponse)
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(apiResponse, errorCode.getHttpStatus());
    }

    /**
     * Handles Spring Security authorization exceptions (e.g., user doesn't have the right role).
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Object>> handleAccessDeniedException(AccessDeniedException ex) {
        log.warn("Access denied: {}", ex.getMessage(), ex);

        ErrorCode errorCode = ErrorCode.AUTH_FORBIDDEN;
        ApiResponse.ErrorResponse errorResponse = ApiResponse.ErrorResponse.builder()
                .code(errorCode.getCode())
                .message(errorCode.getMessage())
                .build();

        ApiResponse<Object> apiResponse = ApiResponse.builder()
                .success(false)
                .error(errorResponse)
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(apiResponse, errorCode.getHttpStatus());
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGenericException(Exception ex) {
        log.error("An unexpected error occurred: {}", ex.getMessage(), ex);

        ErrorCode errorCode = ErrorCode.INTERNAL_ERROR;
        ApiResponse.ErrorResponse errorResponse = ApiResponse.ErrorResponse.builder()
                .code(errorCode.getCode())
                .message(errorCode.getMessage())
                .build();

        ApiResponse<Object> apiResponse = ApiResponse.builder()
                .success(false)
                .error(errorResponse)
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(apiResponse, errorCode.getHttpStatus());
    }
}
