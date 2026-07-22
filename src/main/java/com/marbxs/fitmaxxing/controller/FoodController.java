package com.marbxs.fitmaxxing.controller;

import com.marbxs.fitmaxxing.dto.FoodRequest;
import com.marbxs.fitmaxxing.dto.FoodResponse;
import com.marbxs.fitmaxxing.entity.User;
import com.marbxs.fitmaxxing.enums.FoodCategory;
import com.marbxs.fitmaxxing.service.FoodService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService foodService;

    @PostMapping
    public FoodResponse create(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody FoodRequest request
    ) {
        return foodService.create(user.getId(), request);
    }

    @GetMapping
    public List<FoodResponse> findAllByUser(
            @AuthenticationPrincipal User user,
            @RequestParam(required = false) FoodCategory category,
            @RequestParam(required = false) String search
    ) {
        if (category != null) {
            return foodService.findByCategory(user.getId(), category);
        }

        if (search != null && !search.isBlank()) {
            return foodService.searchByName(user.getId(), search);
        }

        return foodService.findAllByUser(user.getId());
    }

    @GetMapping("/{id}")
    public FoodResponse findById(
            @PathVariable Long id,
            @AuthenticationPrincipal User user
    ) {
        return foodService.findById(user.getId(), id);
    }

    @PutMapping("/{id}")
    public FoodResponse update(
            @PathVariable Long id,
            @AuthenticationPrincipal User user,
            @Valid @RequestBody FoodRequest request
    ) {
        return foodService.update(user.getId(), id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id,
            @AuthenticationPrincipal User user
    ) {
        foodService.delete(user.getId(), id);
    }
}