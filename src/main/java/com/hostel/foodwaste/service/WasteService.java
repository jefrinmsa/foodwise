package com.hostel.foodwaste.service;

import com.hostel.foodwaste.model.WasteLog;
import com.hostel.foodwaste.repository.WasteLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WasteService {

    @Autowired
    private WasteLogRepository wasteLogRepository;

    public WasteLog saveWasteLog(WasteLog log) {
        return wasteLogRepository.save(log);
    }

    public List<WasteLog> getWasteLogsListByDateRange(Long hostelId, LocalDate start, LocalDate end) {
        return wasteLogRepository.findByHostelIdAndDateBetween(hostelId, start, end);
    }
    
    public WasteLog getLatestWasteLog(Long hostelId, String mealSlot) {
        return wasteLogRepository.findTopByHostelIdAndMealSlotOrderByIdDesc(hostelId, mealSlot);
    }
}
