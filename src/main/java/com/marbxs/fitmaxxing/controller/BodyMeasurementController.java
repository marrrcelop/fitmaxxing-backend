package com.marbxs.fitmaxxing.controller;

import com.marbxs.fitmaxxing.dto.BodyMeasurementRequest;
import com.marbxs.fitmaxxing.dto.BodyMeasurementResponse;
import com.marbxs.fitmaxxing.service.BodyMeasurementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/body-measurements")
@RequiredArgsConstructor
public class BodyMeasurementController {

    private final BodyMeasurementService bodyMeasurementService;

    @PostMapping
    public BodyMeasurementResponse create(
            @RequestParam Long userId,
            @Valid @RequestBody BodyMeasurementRequest request
    ) {
        return bodyMeasurementService.create(userId, request);
    }

    @GetMapping
    public List<BodyMeasurementResponse> findAllByUser(@RequestParam Long userId) {
        return bodyMeasurementService.findAllByUser(userId);
    }

    @GetMapping("/{id}")
    public BodyMeasurementResponse findById(
            @PathVariable Long id,
            @RequestParam Long userId
    ) {
        return bodyMeasurementService.findById(userId, id);
    }

    @PutMapping("/{id}")
    public BodyMeasurementResponse update(
            @PathVariable Long id,
            @RequestParam Long userId,
            @Valid @RequestBody BodyMeasurementRequest request
    ) {
        return bodyMeasurementService.update(userId, id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id,
            @RequestParam Long userId
    ) {
        bodyMeasurementService.delete(userId, id);
    }
}

