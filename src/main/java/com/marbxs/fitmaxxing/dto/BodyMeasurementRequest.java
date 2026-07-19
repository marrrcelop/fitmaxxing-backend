package com.marbxs.fitmaxxing.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BodyMeasurementRequest(

        @NotNull(message = "La fecha de medición es obligatoria")
        LocalDate measurementDate,

        @NotNull(message = "El peso es obligatorio")
        @DecimalMin(value = "1.00", message = "El peso debe ser mayor a 0")
        BigDecimal weightKg,

        BigDecimal waistCm,

        BigDecimal chestCm,

        BigDecimal hipCm,

        BigDecimal neckCm,

        BigDecimal leftArmCm,

        BigDecimal rightArmCm,

        BigDecimal leftThighCm,

        BigDecimal rightThighCm,

        BigDecimal bodyFatPercentage,

        @Size(max = 500, message = "Las observaciones no pueden superar los 500 caracteres")
        String notes
) {
}
