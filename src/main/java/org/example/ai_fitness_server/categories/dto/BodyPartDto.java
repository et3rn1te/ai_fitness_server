package org.example.ai_fitness_server.categories.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BodyPartDto {
    private Long id;
    private String name;
    private String imageUrl;
}
