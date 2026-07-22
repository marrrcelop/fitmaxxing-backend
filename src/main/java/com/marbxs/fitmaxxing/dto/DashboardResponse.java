package com.marbxs.fitmaxxing.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record DashboardResponse(
        Long userId,
        LocalDate date,
        BigDecimal currentWeightKg,
        BigDecimal weightChangeKg,
        BigDecimal latestWaistCm,
        BigDecimal totalCalories,
        BigDecimal totalProteinG,
        BigDecimal totalCarbsG,
        BigDecimal totalFatG,
        List<DashboardMealSummaryResponse> meals
) {
}
