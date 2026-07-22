package com.marbxs.fitmaxxing.controller;

import com.marbxs.fitmaxxing.dto.BodyMeasurementRequest;
import com.marbxs.fitmaxxing.dto.BodyMeasurementResponse;
import com.marbxs.fitmaxxing.entity.User;
import com.marbxs.fitmaxxing.service.BodyMeasurementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/body-measurements")
@RequiredArgsConstructor
public class BodyMeasurementController {

    private final BodyMeasurementService bodyMeasurementService;

    @PostMapping
    public BodyMeasurementResponse create(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody BodyMeasurementRequest request
    ) {
        return bodyMeasurementService.create(user.getId(), request);
    }

    @GetMapping
    public List<BodyMeasurementResponse> findAllByUser(
            @AuthenticationPrincipal User user
    ) {
        return bodyMeasurementService.findAllByUser(user.getId());
    }

    @GetMapping("/{id}")
    public BodyMeasurementResponse findById(
            @PathVariable Long id,
            @AuthenticationPrincipal User user
    ) {
        return bodyMeasurementService.findById(user.getId(), id);
    }

    @PutMapping("/{id}")
    public BodyMeasurementResponse update(
            @PathVariable Long id,
            @AuthenticationPrincipal User user,
            @Valid @RequestBody BodyMeasurementRequest request
    ) {
        return bodyMeasurementService.update(user.getId(), id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id,
            @AuthenticationPrincipal User user
    ) {
        bodyMeasurementService.delete(user.getId(), id);
    }
}
