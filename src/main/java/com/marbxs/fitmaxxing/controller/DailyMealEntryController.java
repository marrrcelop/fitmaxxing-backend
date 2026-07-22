package com.marbxs.fitmaxxing.controller;

import com.marbxs.fitmaxxing.dto.DailyMealEntryRequest;
import com.marbxs.fitmaxxing.dto.DailyMealEntryResponse;
import com.marbxs.fitmaxxing.enums.MealType;
import com.marbxs.fitmaxxing.service.DailyMealEntryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
            @RequestParam Long userId,
            @Valid @RequestBody DailyMealEntryRequest request
    ) {
        return dailyMealEntryService.create(userId, request);
    }

    @GetMapping
    public List<DailyMealEntryResponse> findByDate(
            @RequestParam Long userId,
            @RequestParam LocalDate date,
            @RequestParam(required = false) MealType mealType
    ) {
        if (mealType != null) {
            return dailyMealEntryService.findByDateAndMealType(userId, date, mealType);
        }

        return dailyMealEntryService.findByDate(userId, date);
    }

    @PutMapping("/{id}")
    public DailyMealEntryResponse update(
            @PathVariable Long id,
            @RequestParam Long userId,
            @Valid @RequestBody DailyMealEntryRequest request
    ) {
        return dailyMealEntryService.update(userId, id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id,
            @RequestParam Long userId
    ) {
        dailyMealEntryService.delete(userId, id);
    }
}
