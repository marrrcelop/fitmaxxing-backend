package com.marbxs.fitmaxxing.dto;

import com.marbxs.fitmaxxing.enums.FoodCategory;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record FoodResponse(
        Long id,
        Long userId,
        String name,
        String description,
        FoodCategory category,
        String portionName,
        BigDecimal calories,
        BigDecimal proteinG,
        BigDecimal carbsG,
        BigDecimal fatG,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}