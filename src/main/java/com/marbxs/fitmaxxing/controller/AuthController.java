package com.marbxs.fitmaxxing.controller;

import com.marbxs.fitmaxxing.dto.AuthResponse;
import com.marbxs.fitmaxxing.dto.LoginRequest;
import com.marbxs.fitmaxxing.dto.RegisterRequest;
import com.marbxs.fitmaxxing.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}