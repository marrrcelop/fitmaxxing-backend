package com.marbxs.fitmaxxing.repository;

import com.marbxs.fitmaxxing.entity.Food;
import com.marbxs.fitmaxxing.enums.FoodCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Long> {

    List<Food> findByUserIdOrderByNameAsc(Long userId);

    List<Food> findByUserIdAndCategoryOrderByNameAsc(Long userId, FoodCategory category);

    List<Food> findByUserIdAndNameContainingIgnoreCaseOrderByNameAsc(Long userId, String name);
}