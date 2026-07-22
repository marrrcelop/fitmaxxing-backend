package com.marbxs.fitmaxxing.dto;

import com.marbxs.fitmaxxing.enums.FoodCategory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record FoodRequest(

        @NotBlank(message = "El nombre del alimento es obligatorio")
        @Size(max = 120, message = "El nombre no puede superar los 120 caracteres")
        String name,

        @Size(max = 500, message = "La descripción no puede superar los 500 caracteres")
        String description,

        @NotNull(message = "La categoría es obligatoria")
        FoodCategory category,

        @NotBlank(message = "El nombre de la porción es obligatorio")
        @Size(max = 80, message = "La porción no puede superar los 80 caracteres")
        String portionName,

        @NotNull(message = "Las calorías son obligatorias")
        @DecimalMin(value = "0.00", message = "Las calorías no pueden ser negativas")
        BigDecimal calories,

        @NotNull(message = "Las proteínas son obligatorias")
        @DecimalMin(value = "0.00", message = "Las proteínas no pueden ser negativas")
        BigDecimal proteinG,

        @NotNull(message = "Los carbohidratos son obligatorios")
        @DecimalMin(value = "0.00", message = "Los carbohidratos no pueden ser negativos")
        BigDecimal carbsG,

        @NotNull(message = "Las grasas son obligatorias")
        @DecimalMin(value = "0.00", message = "Las grasas no pueden ser negativas")
        BigDecimal fatG
) {
}