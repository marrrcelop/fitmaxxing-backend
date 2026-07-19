package com.marbxs.fitmaxxing.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record BodyMeasurementResponse(
        Long id,
        Long userId,
        LocalDate measurementDate,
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
        String notes,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}