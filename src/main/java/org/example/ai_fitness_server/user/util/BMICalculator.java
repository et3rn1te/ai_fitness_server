package org.example.ai_fitness_server.user.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BMICalculator {

    /**
     * Calculate BMI = weight (kg) / (height (m))^2
     *
     * @param weightKg Weight in kilograms
     * @param heightCm Height in centimeters
     * @return BMI rounded to 1 decimal place
     */
    public static BigDecimal calculateBMI(BigDecimal weightKg, BigDecimal heightCm) {
        if (weightKg == null || heightCm == null || heightCm.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Weight and height must be provided and height must be greater than 0");
        }

        // Convert height from cm to meters
        BigDecimal heightM = heightCm.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);

        // BMI = weight / (height^2)
        BigDecimal heightSquared = heightM.multiply(heightM);
        BigDecimal bmi = weightKg.divide(heightSquared, 2, RoundingMode.HALF_UP);

        return bmi;
    }

    /**
     * Get BMI category
     */
    public static String getBMICategory(BigDecimal bmi) {
        if (bmi == null) return null;
        double bmiValue = bmi.doubleValue();
        if (bmiValue < 18.5) return "UNDERWEIGHT";
        if (bmiValue < 25) return "NORMAL";
        if (bmiValue < 30) return "OVERWEIGHT";
        return "OBESE";
    }
}