package org.example.ai_fitness_server.user.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeightEntryResponse {
    private Long id;
    private BigDecimal weight;
    private BigDecimal bmi;
    private LocalDate recordedDate;
    private String note;
    private String bmiCategory; // UNDERWEIGHT, NORMAL, OVERWEIGHT, OBESE
    private LocalDateTime createdAt;
}
