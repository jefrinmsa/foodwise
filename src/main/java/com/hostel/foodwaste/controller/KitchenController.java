package com.hostel.foodwaste.controller;

import com.hostel.foodwaste.dto.PredictionRequestDTO;
import com.hostel.foodwaste.model.FoodPrediction;
import com.hostel.foodwaste.model.Hostel;
import com.hostel.foodwaste.model.WasteLog;
import com.hostel.foodwaste.repository.HostelRepository;
import com.hostel.foodwaste.service.PredictionService;
import com.hostel.foodwaste.service.WasteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;

@Controller
@RequestMapping("/kitchen")
public class KitchenController {

    @Autowired
    private PredictionService predictionService;

    @Autowired
    private WasteService wasteService;

    @Autowired
    private HostelRepository hostelRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // In real app, hostel comes from logged in user auth context
        Hostel fallbackHostel = hostelRepository.findById(1L).orElse(new Hostel());

        FoodPrediction todayBreakfast = predictionService.getPrediction(fallbackHostel.getId(), LocalDate.now(), "BREAKFAST");
        
        // If no prediction yet, simulate request
        if(todayBreakfast == null){
            PredictionRequestDTO req = new PredictionRequestDTO();
            req.setDay_of_week(LocalDate.now().getDayOfWeek().getValue());
            req.setIs_holiday(false);
            req.setIs_exam_day(false);
            req.setMenu_type("veg");
            req.setHistorical_avg_attendance(200);
            req.setPrevious_waste_percentage(5.0);

            todayBreakfast = predictionService.generateAndSavePrediction(fallbackHostel, LocalDate.now(), "BREAKFAST", req);
        }

        model.addAttribute("breakfastPrediction", todayBreakfast);
        return "kitchen/dashboard";
    }

    @GetMapping("/waste-log")
    public String wasteLogForm(Model model) {
        model.addAttribute("wasteLog", new WasteLog());
        return "kitchen/waste-log";
    }

    @PostMapping("/waste-log")
    public String saveWasteLog(WasteLog wasteLog) {
        wasteLog.setDate(LocalDate.now());
        
        // Ensure hostel is set so save doesn't fail
        if (wasteLog.getHostel() == null) {
            Hostel fallback = hostelRepository.findById(1L).orElse(null);
            wasteLog.setHostel(fallback);
        }
        
        wasteService.saveWasteLog(wasteLog);
        return "redirect:/kitchen/dashboard?wasteLogged";
    }
}
