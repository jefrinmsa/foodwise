package com.hostel.foodwaste.repository;

import com.hostel.foodwaste.model.CalendarEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CalendarEventRepository extends JpaRepository<CalendarEvent, Long> {
    List<CalendarEvent> findByHostelIdAndDateBetween(Long hostelId, LocalDate startDate, LocalDate endDate);
    Optional<CalendarEvent> findByHostelIdAndDateAndEventType(Long hostelId, LocalDate date, String eventType);
    List<CalendarEvent> findByHostelIdAndDate(Long hostelId, LocalDate date);
}
