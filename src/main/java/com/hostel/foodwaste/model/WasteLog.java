package com.hostel.foodwaste.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "waste_logs")
public class WasteLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String mealSlot;
    
    private Integer servedCount;
    private Double wastedKg;
    private Integer wastedPlates;
    
    // donationStatus: PENDING, NOTIFIED, NONE
    private String donationStatus = "PENDING";

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "logged_by")
    private User loggedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hostel_id")
    private Hostel hostel;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getMealSlot() { return mealSlot; }
    public void setMealSlot(String mealSlot) { this.mealSlot = mealSlot; }
    public Integer getServedCount() { return servedCount; }
    public void setServedCount(Integer servedCount) { this.servedCount = servedCount; }
    public Double getWastedKg() { return wastedKg; }
    public void setWastedKg(Double wastedKg) { this.wastedKg = wastedKg; }
    public Integer getWastedPlates() { return wastedPlates; }
    public void setWastedPlates(Integer wastedPlates) { this.wastedPlates = wastedPlates; }
    public String getDonationStatus() { return donationStatus; }
    public void setDonationStatus(String donationStatus) { this.donationStatus = donationStatus; }
    public User getLoggedBy() { return loggedBy; }
    public void setLoggedBy(User loggedBy) { this.loggedBy = loggedBy; }
    public Hostel getHostel() { return hostel; }
    public void setHostel(Hostel hostel) { this.hostel = hostel; }
    public WasteLog() {}
}
