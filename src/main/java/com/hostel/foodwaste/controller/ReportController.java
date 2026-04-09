package com.hostel.foodwaste.controller;

import com.hostel.foodwaste.model.FoodPrediction;
import com.hostel.foodwaste.model.WasteLog;
import com.hostel.foodwaste.service.PredictionService;
import com.hostel.foodwaste.service.WasteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Controller
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private WasteService wasteService;

    @Autowired
    private PredictionService predictionService;

    @GetMapping("/analytics")
    public String analytics(Model model) {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(6); // Last 7 days including today

        // 1. Fetch Waste Logs
        List<WasteLog> logs = wasteService.getWasteLogsListByDateRange(1L, start, end);
        
        // Group by Date for Chart 1
        Map<String, Double> dailyWaste = new TreeMap<>();
        Map<String, Integer> dailyActuals = new TreeMap<>();
        Map<String, Integer> dailyPredicted = new TreeMap<>();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd");

        // Initialize maps with 0 for the past 7 days to ensure gaps are filled
        for (int i = 0; i <= 6; i++) {
            String dateLabel = start.plusDays(i).format(formatter);
            dailyWaste.put(dateLabel, 0.0);
            dailyActuals.put(dateLabel, 0);
            dailyPredicted.put(dateLabel, 0);
        }

        for (WasteLog log : logs) {
            String label = log.getDate().format(formatter);
            if (log.getWastedKg() != null) {
                dailyWaste.put(label, dailyWaste.get(label) + log.getWastedKg());
            }
            if (log.getServedCount() != null) {
                dailyActuals.put(label, dailyActuals.get(label) + log.getServedCount());
            }
        }

        // 2. Fetch Predictions for Accuracy Chart
        // Since we don't have a date range method for predictions, we can loop through the days
        for (int i = 0; i <= 6; i++) {
            LocalDate iterDate = start.plusDays(i);
            String label = iterDate.format(formatter);
            
            // Assume predicting lunch for standard accuracy chart to keep simple
            FoodPrediction pred = predictionService.getPrediction(1L, iterDate, "LUNCH");
            if (pred != null && pred.getPredictedCount() != null) {
                // Add buffer count if you prefer to show cooked amount, or raw predicted if you want strict accuracy
                dailyPredicted.put(label, dailyPredicted.get(label) + pred.getPredictedCount());
            }
        }

        model.addAttribute("chartLabels", new ArrayList<>(dailyWaste.keySet()));
        model.addAttribute("wasteData", new ArrayList<>(dailyWaste.values()));
        
        model.addAttribute("predictedData", new ArrayList<>(dailyPredicted.values()));
        model.addAttribute("actualData", new ArrayList<>(dailyActuals.values()));

        return "reports/analytics";
    }
}
