package com.marbxs.fitmaxxing.dto;

import com.marbxs.fitmaxxing.dto.UserResponse;

public record AuthResponse(
        String token,
        String tokenType,
        UserResponse user
) {
}