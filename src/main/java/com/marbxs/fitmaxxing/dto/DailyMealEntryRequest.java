package com.marbxs.fitmaxxing.dto;

import com.marbxs.fitmaxxing.enums.MealType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DailyMealEntryRequest(

        @NotNull(message = "El alimento es obligatorio")
        Long foodId,

        @NotNull(message = "La fecha es obligatoria")
        LocalDate mealDate,

        @NotNull(message = "El tipo de comida es obligatorio")
        MealType mealType,

        @NotNull(message = "La cantidad de porciones es obligatoria")
        @DecimalMin(value = "0.01", message = "La cantidad de porciones debe ser mayor a 0")
        BigDecimal servings
) {
}