package com.hostel.foodwaste.service;

import com.hostel.foodwaste.model.AttendanceLog;
import com.hostel.foodwaste.repository.AttendanceLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceLogRepository attendanceLogRepository;

    public AttendanceLog saveAttendance(AttendanceLog log) {
        return attendanceLogRepository.save(log);
    }

    public AttendanceLog getAttendance(Long hostelId, LocalDate date, String mealSlot) {
        return attendanceLogRepository.findTopByHostelIdAndDateAndMealSlotOrderByIdDesc(hostelId, date, mealSlot);
    }
}
