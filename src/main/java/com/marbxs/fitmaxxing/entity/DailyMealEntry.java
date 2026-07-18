package com.marbxs.fitmaxxing.entity;

import com.marbxs.fitmaxxing.enums.MealType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "daily_meal_entries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DailyMealEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Usuario dueño del registro diario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Alimento original. Puede quedar null si el alimento fue eliminado.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_id")
    private Food food;

    @Column(name = "meal_date", nullable = false)
    private LocalDate mealDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "meal_type", nullable = false, length = 30)
    private MealType mealType;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal servings;

    // Copia de los datos del alimento al momento de agregarlo al día
    @Column(name = "food_name_snapshot", nullable = false, length = 120)
    private String foodNameSnapshot;

    @Column(name = "portion_name_snapshot", nullable = false, length = 80)
    private String portionNameSnapshot;

    @Column(name = "calories_snapshot", nullable = false, precision = 8, scale = 2)
    private BigDecimal caloriesSnapshot;

    @Column(name = "protein_g_snapshot", nullable = false, precision = 8, scale = 2)
    private BigDecimal proteinGSnapshot;

    @Column(name = "carbs_g_snapshot", nullable = false, precision = 8, scale = 2)
    private BigDecimal carbsGSnapshot;

    @Column(name = "fat_g_snapshot", nullable = false, precision = 8, scale = 2)
    private BigDecimal fatGSnapshot;

    // Totales calculados según la cantidad de porciones
    @Column(name = "total_calories", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalCalories;

    @Column(name = "total_protein_g", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalProteinG;

    @Column(name = "total_carbs_g", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalCarbsG;

    @Column(name = "total_fat_g", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalFatG;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}