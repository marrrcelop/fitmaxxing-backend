package com.marbxs.fitmaxxing.service;

import com.marbxs.fitmaxxing.dto.FoodRequest;
import com.marbxs.fitmaxxing.dto.FoodResponse;
import com.marbxs.fitmaxxing.entity.Food;
import com.marbxs.fitmaxxing.entity.User;
import com.marbxs.fitmaxxing.enums.FoodCategory;
import com.marbxs.fitmaxxing.repository.FoodRepository;
import com.marbxs.fitmaxxing.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FoodService {

    private final FoodRepository foodRepository;
    private final UserRepository userRepository;

    public FoodResponse create(Long userId, FoodRequest request) {
        User user = findUserById(userId);

        Food food = Food.builder()
                .user(user)
                .name(request.name())
                .description(request.description())
                .category(request.category())
                .portionName(request.portionName())
                .calories(request.calories())
                .proteinG(request.proteinG())
                .carbsG(request.carbsG())
                .fatG(request.fatG())
                .build();

        Food savedFood = foodRepository.save(food);

        return toResponse(savedFood);
    }

    @Transactional(readOnly = true)
    public List<FoodResponse> findAllByUser(Long userId) {
        findUserById(userId);

        return foodRepository.findByUserIdOrderByNameAsc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<FoodResponse> findByCategory(Long userId, FoodCategory category) {
        findUserById(userId);

        return foodRepository.findByUserIdAndCategoryOrderByNameAsc(userId, category)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<FoodResponse> searchByName(Long userId, String name) {
        findUserById(userId);

        return foodRepository.findByUserIdAndNameContainingIgnoreCaseOrderByNameAsc(userId, name)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public FoodResponse findById(Long userId, Long foodId) {
        Food food = findFoodByUser(userId, foodId);
        return toResponse(food);
    }

    public FoodResponse update(Long userId, Long foodId, FoodRequest request) {
        Food food = findFoodByUser(userId, foodId);

        food.setName(request.name());
        food.setDescription(request.description());
        food.setCategory(request.category());
        food.setPortionName(request.portionName());
        food.setCalories(request.calories());
        food.setProteinG(request.proteinG());
        food.setCarbsG(request.carbsG());
        food.setFatG(request.fatG());

        return toResponse(food);
    }

    public void delete(Long userId, Long foodId) {
        Food food = findFoodByUser(userId, foodId);
        foodRepository.delete(food);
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

    private FoodResponse toResponse(Food food) {
        return new FoodResponse(
                food.getId(),
                food.getUser().getId(),
                food.getName(),
                food.getDescription(),
                food.getCategory(),
                food.getPortionName(),
                food.getCalories(),
                food.getProteinG(),
                food.getCarbsG(),
                food.getFatG(),
                food.getCreatedAt(),
                food.getUpdatedAt()
        );
    }
}
