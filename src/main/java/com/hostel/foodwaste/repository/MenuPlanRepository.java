package com.hostel.foodwaste.repository;

import com.hostel.foodwaste.model.MenuPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;

public interface MenuPlanRepository extends JpaRepository<MenuPlan, Long> {
    MenuPlan findTopByHostelIdAndDateAndMealSlotOrderByIdDesc(Long hostelId, LocalDate date, String mealSlot);
}
