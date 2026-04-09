package com.hostel.foodwaste.repository;

import com.hostel.foodwaste.model.AttendanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface AttendanceLogRepository extends JpaRepository<AttendanceLog, Long> {
    List<AttendanceLog> findByHostelIdAndDate(Long hostelId, LocalDate date);
    AttendanceLog findTopByHostelIdAndDateAndMealSlotOrderByIdDesc(Long hostelId, LocalDate date, String mealSlot);
}
