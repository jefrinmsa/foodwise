package com.hostel.foodwaste.repository;

import com.hostel.foodwaste.model.FoodPrediction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface FoodPredictionRepository extends JpaRepository<FoodPrediction, Long> {
    List<FoodPrediction> findByHostelIdAndDate(Long hostelId, LocalDate date);
    FoodPrediction findTopByHostelIdAndDateAndMealSlotOrderByIdDesc(Long hostelId, LocalDate date, String mealSlot);
}
