package org.example.ai_fitness_server.user.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

// ========== REQUEST ==========

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateWeightEntryRequest {

    @NotNull(message = "Weight is required")
    @DecimalMin(value = "20.0", message = "Weight must be at least 20 kg")
    @DecimalMax(value = "500.0", message = "Weight must not exceed 500 kg")
    @Digits(integer = 3, fraction = 1)
    private BigDecimal weight;

    @NotNull(message = "Recorded date is required")
    @PastOrPresent(message = "Recorded date cannot be in the future")
    private LocalDate recordedDate;

    @Size(max = 255, message = "Note must not exceed 255 characters")
    private String note;
}
