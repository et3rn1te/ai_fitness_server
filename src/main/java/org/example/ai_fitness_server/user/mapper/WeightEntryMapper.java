package org.example.ai_fitness_server.user.mapper;

import org.example.ai_fitness_server.user.dto.*;
import org.example.ai_fitness_server.user.model.WeightEntry;
import org.mapstruct.*;

import java.math.BigDecimal;
import java.util.List;

@Mapper(componentModel = "spring")
public interface WeightEntryMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "bmi", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    WeightEntry toEntity(CreateWeightEntryRequest request);

    @Mapping(target = "bmiCategory", expression = "java(getBmiCategory(entity.getBmi()))")
    WeightEntryResponse toResponse(WeightEntry entity);

    List<WeightEntryResponse> toResponseList(List<WeightEntry> entities);

    /**
     * Helper method to calculate BMI category
     */
    default String getBmiCategory(BigDecimal bmi) {
        if (bmi == null) return null;
        double bmiValue = bmi.doubleValue();
        if (bmiValue < 18.5) return "UNDERWEIGHT";
        if (bmiValue < 25) return "NORMAL";
        if (bmiValue < 30) return "OVERWEIGHT";
        return "OBESE";
    }
}