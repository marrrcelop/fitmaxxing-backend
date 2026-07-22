package com.marbxs.fitmaxxing.controller;

import com.marbxs.fitmaxxing.dto.DailyMealEntryRequest;
import com.marbxs.fitmaxxing.dto.DailyMealEntryResponse;
import com.marbxs.fitmaxxing.entity.User;
import com.marbxs.fitmaxxing.enums.MealType;
import com.marbxs.fitmaxxing.service.DailyMealEntryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/daily-meals")
@RequiredArgsConstructor
public class DailyMealEntryController {

    private final DailyMealEntryService dailyMealEntryService;

    @PostMapping
    public DailyMealEntryResponse create(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody DailyMealEntryRequest request
    ) {
        return dailyMealEntryService.create(user.getId(), request);
    }

    @GetMapping
    public List<DailyMealEntryResponse> findByDate(
            @AuthenticationPrincipal User user,
            @RequestParam LocalDate date,
            @RequestParam(required = false) MealType mealType
    ) {
        if (mealType != null) {
            return dailyMealEntryService.findByDateAndMealType(user.getId(), date, mealType);
        }

        return dailyMealEntryService.findByDate(user.getId(), date);
    }

    @PutMapping("/{id}")
    public DailyMealEntryResponse update(
            @PathVariable Long id,
            @AuthenticationPrincipal User user,
            @Valid @RequestBody DailyMealEntryRequest request
    ) {
        return dailyMealEntryService.update(user.getId(), id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id,
            @AuthenticationPrincipal User user
    ) {
        dailyMealEntryService.delete(user.getId(), id);
    }
}