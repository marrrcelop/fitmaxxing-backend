package com.marbxs.fitmaxxing.service;

import com.marbxs.fitmaxxing.dto.DailyMealEntryRequest;
import com.marbxs.fitmaxxing.dto.DailyMealEntryResponse;
import com.marbxs.fitmaxxing.entity.DailyMealEntry;
import com.marbxs.fitmaxxing.entity.Food;
import com.marbxs.fitmaxxing.entity.User;
import com.marbxs.fitmaxxing.enums.MealType;
import com.marbxs.fitmaxxing.repository.DailyMealEntryRepository;
import com.marbxs.fitmaxxing.repository.FoodRepository;
import com.marbxs.fitmaxxing.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DailyMealEntryService {

    private final DailyMealEntryRepository dailyMealEntryRepository;
    private final UserRepository userRepository;
    private final FoodRepository foodRepository;

    public DailyMealEntryResponse create(Long userId, DailyMealEntryRequest request) {
        User user = findUserById(userId);
        Food food = findFoodByUser(userId, request.foodId());

        DailyMealEntry entry = DailyMealEntry.builder()
                .user(user)
                .food(food)
                .mealDate(request.mealDate())
                .mealType(request.mealType())
                .servings(request.servings())
                .foodNameSnapshot(food.getName())
                .portionNameSnapshot(food.getPortionName())
                .caloriesSnapshot(food.getCalories())
                .proteinGSnapshot(food.getProteinG())
                .carbsGSnapshot(food.getCarbsG())
                .fatGSnapshot(food.getFatG())
                .totalCalories(food.getCalories().multiply(request.servings()))
                .totalProteinG(food.getProteinG().multiply(request.servings()))
                .totalCarbsG(food.getCarbsG().multiply(request.servings()))
                .totalFatG(food.getFatG().multiply(request.servings()))
                .build();

        DailyMealEntry savedEntry = dailyMealEntryRepository.save(entry);

        return toResponse(savedEntry);
    }

    @Transactional(readOnly = true)
    public List<DailyMealEntryResponse> findByDate(Long userId, LocalDate date) {
        findUserById(userId);

        return dailyMealEntryRepository.findByUserIdAndMealDateOrderByCreatedAtAsc(userId, date)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DailyMealEntryResponse> findByDateAndMealType(
            Long userId,
            LocalDate date,
            MealType mealType
    ) {
        findUserById(userId);

        return dailyMealEntryRepository
                .findByUserIdAndMealDateAndMealTypeOrderByCreatedAtAsc(userId, date, mealType)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DailyMealEntryResponse update(Long userId, Long entryId, DailyMealEntryRequest request) {
        DailyMealEntry entry = findEntryByUser(userId, entryId);
        Food food = findFoodByUser(userId, request.foodId());

        entry.setFood(food);
        entry.setMealDate(request.mealDate());
        entry.setMealType(request.mealType());
        entry.setServings(request.servings());

        entry.setFoodNameSnapshot(food.getName());
        entry.setPortionNameSnapshot(food.getPortionName());
        entry.setCaloriesSnapshot(food.getCalories());
        entry.setProteinGSnapshot(food.getProteinG());
        entry.setCarbsGSnapshot(food.getCarbsG());
        entry.setFatGSnapshot(food.getFatG());

        entry.setTotalCalories(food.getCalories().multiply(request.servings()));
        entry.setTotalProteinG(food.getProteinG().multiply(request.servings()));
        entry.setTotalCarbsG(food.getCarbsG().multiply(request.servings()));
        entry.setTotalFatG(food.getFatG().multiply(request.servings()));

        return toResponse(entry);
    }

    public void delete(Long userId, Long entryId) {
        DailyMealEntry entry = findEntryByUser(userId, entryId);
        dailyMealEntryRepository.delete(entry);
    }

    private User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));
    }

    private Food findFoodByUser(Long userId, Long foodId) {
        return foodRepository.findById(foodId)
                .filter(food -> food.getUser().getId().equals(userId))
                .orElseThrow(() -> new EntityNotFoundException("Alimento no encontrado"));
    }

    private DailyMealEntry findEntryByUser(Long userId, Long entryId) {
        return dailyMealEntryRepository.findById(entryId)
                .filter(entry -> entry.getUser().getId().equals(userId))
                .orElseThrow(() -> new EntityNotFoundException("Registro de comida no encontrado"));
    }

    private DailyMealEntryResponse toResponse(DailyMealEntry entry) {
        return new DailyMealEntryResponse(
                entry.getId(),
                entry.getUser().getId(),
                entry.getFood() != null ? entry.getFood().getId() : null,
                entry.getMealDate(),
                entry.getMealType(),
                entry.getServings(),
                entry.getFoodNameSnapshot(),
                entry.getPortionNameSnapshot(),
                entry.getCaloriesSnapshot(),
                entry.getProteinGSnapshot(),
                entry.getCarbsGSnapshot(),
                entry.getFatGSnapshot(),
                entry.getTotalCalories(),
                entry.getTotalProteinG(),
                entry.getTotalCarbsG(),
                entry.getTotalFatG(),
                entry.getCreatedAt(),
                entry.getUpdatedAt()
        );
    }
}