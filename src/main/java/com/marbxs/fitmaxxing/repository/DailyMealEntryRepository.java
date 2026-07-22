package com.marbxs.fitmaxxing.repository;

import com.marbxs.fitmaxxing.entity.DailyMealEntry;
import com.marbxs.fitmaxxing.enums.MealType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface DailyMealEntryRepository extends JpaRepository<DailyMealEntry, Long> {

    List<DailyMealEntry> findByUserIdAndMealDateOrderByCreatedAtAsc(Long userId, LocalDate mealDate);

    List<DailyMealEntry> findByUserIdAndMealDateAndMealTypeOrderByCreatedAtAsc(
            Long userId,
            LocalDate mealDate,
            MealType mealType
    );
}