package com.marbxs.fitmaxxing.dto;

import com.marbxs.fitmaxxing.enums.MealType;

import java.math.BigDecimal;

public record DashboardMealSummaryResponse(
        Long id,
        MealType mealType,
        String foodName,
        BigDecimal servings,
        BigDecimal totalCalories,
        BigDecimal totalProteinG,
        BigDecimal totalCarbsG,
        BigDecimal totalFatG
) {
}
