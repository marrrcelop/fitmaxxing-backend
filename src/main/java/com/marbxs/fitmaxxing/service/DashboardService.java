package com.marbxs.fitmaxxing.service;

import com.marbxs.fitmaxxing.dto.DashboardMealSummaryResponse;
import com.marbxs.fitmaxxing.dto.DashboardResponse;
import com.marbxs.fitmaxxing.entity.BodyMeasurement;
import com.marbxs.fitmaxxing.entity.DailyMealEntry;
import com.marbxs.fitmaxxing.repository.BodyMeasurementRepository;
import com.marbxs.fitmaxxing.repository.DailyMealEntryRepository;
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
@Transactional(readOnly = true)
public class DashboardService {

    private final UserRepository userRepository;
    private final BodyMeasurementRepository bodyMeasurementRepository;
    private final DailyMealEntryRepository dailyMealEntryRepository;

    public DashboardResponse getDashboard(Long userId, LocalDate date) {
        if (!userRepository.existsById(userId)) {
            throw new EntityNotFoundException("Usuario no encontrado");
        }

        List<BodyMeasurement> measurements =
                bodyMeasurementRepository.findByUserIdOrderByMeasurementDateDesc(userId);

        BodyMeasurement latestMeasurement = measurements.isEmpty() ? null : measurements.get(0);
        BodyMeasurement previousMeasurement = measurements.size() > 1 ? measurements.get(1) : null;

        BigDecimal currentWeightKg = latestMeasurement != null
                ? latestMeasurement.getWeightKg()
                : BigDecimal.ZERO;

        BigDecimal weightChangeKg = latestMeasurement != null && previousMeasurement != null
                ? latestMeasurement.getWeightKg().subtract(previousMeasurement.getWeightKg())
                : BigDecimal.ZERO;

        BigDecimal latestWaistCm = latestMeasurement != null && latestMeasurement.getWaistCm() != null
                ? latestMeasurement.getWaistCm()
                : BigDecimal.ZERO;

        List<DailyMealEntry> entries =
                dailyMealEntryRepository.findByUserIdAndMealDateOrderByCreatedAtAsc(userId, date);

        BigDecimal totalCalories = sumCalories(entries);
        BigDecimal totalProteinG = sumProtein(entries);
        BigDecimal totalCarbsG = sumCarbs(entries);
        BigDecimal totalFatG = sumFat(entries);

        List<DashboardMealSummaryResponse> meals = entries.stream()
                .map(this::toMealSummary)
                .toList();

        return new DashboardResponse(
                userId,
                date,
                currentWeightKg,
                weightChangeKg,
                latestWaistCm,
                totalCalories,
                totalProteinG,
                totalCarbsG,
                totalFatG,
                meals
        );
    }

    private BigDecimal sumCalories(List<DailyMealEntry> entries) {
        return entries.stream()
                .map(DailyMealEntry::getTotalCalories)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal sumProtein(List<DailyMealEntry> entries) {
        return entries.stream()
                .map(DailyMealEntry::getTotalProteinG)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal sumCarbs(List<DailyMealEntry> entries) {
        return entries.stream()
                .map(DailyMealEntry::getTotalCarbsG)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal sumFat(List<DailyMealEntry> entries) {
        return entries.stream()
                .map(DailyMealEntry::getTotalFatG)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private DashboardMealSummaryResponse toMealSummary(DailyMealEntry entry) {
        return new DashboardMealSummaryResponse(
                entry.getId(),
                entry.getMealType(),
                entry.getFoodNameSnapshot(),
                entry.getServings(),
                entry.getTotalCalories(),
                entry.getTotalProteinG(),
                entry.getTotalCarbsG(),
                entry.getTotalFatG()
        );
    }
}
