package com.hostel.foodwaste.dto;


public class PredictionResponseDTO {
    private Integer predicted_meals;
    private String error;

    public Integer getPredicted_meals() { return predicted_meals; }
    public void setPredicted_meals(Integer predicted_meals) { this.predicted_meals = predicted_meals; }
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    public PredictionResponseDTO() {}
}
