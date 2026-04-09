package com.hostel.foodwaste.dto;


public class PredictionRequestDTO {
    private Integer day_of_week;
    private Boolean is_holiday;
    private Boolean is_exam_day;
    private String menu_type;
    private Integer historical_avg_attendance;
    private Double previous_waste_percentage;

    public Integer getDay_of_week() { return day_of_week; }
    public void setDay_of_week(Integer day_of_week) { this.day_of_week = day_of_week; }
    public Boolean getIs_holiday() { return is_holiday; }
    public void setIs_holiday(Boolean is_holiday) { this.is_holiday = is_holiday; }
    public Boolean getIs_exam_day() { return is_exam_day; }
    public void setIs_exam_day(Boolean is_exam_day) { this.is_exam_day = is_exam_day; }
    public String getMenu_type() { return menu_type; }
    public void setMenu_type(String menu_type) { this.menu_type = menu_type; }
    public Integer getHistorical_avg_attendance() { return historical_avg_attendance; }
    public void setHistorical_avg_attendance(Integer historical_avg_attendance) { this.historical_avg_attendance = historical_avg_attendance; }
    public Double getPrevious_waste_percentage() { return previous_waste_percentage; }
    public void setPrevious_waste_percentage(Double previous_waste_percentage) { this.previous_waste_percentage = previous_waste_percentage; }
    public PredictionRequestDTO() {}
}
