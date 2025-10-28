package org.example.ai_fitness_server.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.ai_fitness_server.user.model.Gender;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private Long id;
    private String email;
    private String name;
    private String avatar;
    private BigDecimal height;
    private BigDecimal currentWeight;
    private Gender gender;
    private Boolean profileCompleted;
    private LocalDateTime createdAt;
}
