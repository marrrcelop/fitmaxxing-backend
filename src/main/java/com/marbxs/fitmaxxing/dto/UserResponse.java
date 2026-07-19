package com.marbxs.fitmaxxing.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String name,
        String email,
        BigDecimal heightCm,
        LocalDate birthDate,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}