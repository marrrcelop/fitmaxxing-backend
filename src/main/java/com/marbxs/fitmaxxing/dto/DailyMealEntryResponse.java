package com.marbxs.fitmaxxing.dto;

import com.marbxs.fitmaxxing.enums.MealType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record DailyMealEntryResponse(
        Long id,
        Long userId,
        Long foodId,
        LocalDate mealDate,
        MealType mealType,
        BigDecimal servings,
        String foodNameSnapshot,
        String portionNameSnapshot,
        BigDecimal caloriesSnapshot,
        BigDecimal proteinGSnapshot,
        BigDecimal carbsGSnapshot,
        BigDecimal fatGSnapshot,
        BigDecimal totalCalories,
        BigDecimal totalProteinG,
        BigDecimal totalCarbsG,
        BigDecimal totalFatG,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
