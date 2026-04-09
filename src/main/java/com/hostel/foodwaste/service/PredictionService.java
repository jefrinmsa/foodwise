package com.hostel.foodwaste.service;

import com.hostel.foodwaste.dto.PredictionRequestDTO;
import com.hostel.foodwaste.dto.PredictionResponseDTO;
import com.hostel.foodwaste.model.FoodPrediction;
import com.hostel.foodwaste.model.Hostel;
import com.hostel.foodwaste.repository.FoodPredictionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

@Service
public class PredictionService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private FoodPredictionRepository predictionRepository;

    @Value("${flask.api.url}")
    private String flaskApiUrl;

    public FoodPrediction generateAndSavePrediction(Hostel hostel, LocalDate date, String mealSlot, 
                                                    PredictionRequestDTO requestDTO) {
        
        // Call Flask API
        String url = flaskApiUrl + "/predict";
        ResponseEntity<PredictionResponseDTO> response = restTemplate.postForEntity(url, requestDTO, PredictionResponseDTO.class);
        
        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            Integer predictedMeals = response.getBody().getPredicted_meals();
            if (predictedMeals == null) {
                predictedMeals = requestDTO.getHistorical_avg_attendance(); // fallback
            }

            // Apply 10% buffer
            Integer bufferCount = (int) Math.ceil(predictedMeals * 1.10);

            // Save to DB
            FoodPrediction prediction = new FoodPrediction();
            prediction.setHostel(hostel);
            prediction.setDate(date);
            prediction.setMealSlot(mealSlot);
            prediction.setPredictedCount(predictedMeals);
            prediction.setBufferCount(bufferCount);
            
            return predictionRepository.save(prediction);
        }
        
        return null;
    }

    public FoodPrediction getPrediction(Long hostelId, LocalDate date, String mealSlot) {
        return predictionRepository.findTopByHostelIdAndDateAndMealSlotOrderByIdDesc(hostelId, date, mealSlot);
    }
}
