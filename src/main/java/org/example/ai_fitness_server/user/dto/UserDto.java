package org.example.ai_fitness_server.user.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class UserDto {
    private Long id;
    private String firebaseUid;
    private String email;
    private String name;
    private String imageUrl;
    private LocalDateTime createdAt;
}
