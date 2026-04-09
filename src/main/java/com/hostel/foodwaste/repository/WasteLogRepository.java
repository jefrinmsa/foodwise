package com.hostel.foodwaste.repository;

import com.hostel.foodwaste.model.WasteLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface WasteLogRepository extends JpaRepository<WasteLog, Long> {
    List<WasteLog> findByHostelIdAndDateBetween(Long hostelId, LocalDate start, LocalDate end);
    WasteLog findTopByHostelIdAndMealSlotOrderByIdDesc(Long hostelId, String mealSlot);
}
