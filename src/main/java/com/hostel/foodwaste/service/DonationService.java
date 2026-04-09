package com.hostel.foodwaste.service;

import com.hostel.foodwaste.model.DonationPartner;
import com.hostel.foodwaste.model.WasteLog;
import com.hostel.foodwaste.repository.DonationPartnerRepository;
import com.hostel.foodwaste.repository.WasteLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonationService {

    @Autowired
    private DonationPartnerRepository partnerRepository;

    @Autowired
    private WasteLogRepository wasteLogRepository;

    public void notifyPartners(Long wasteLogId) {
        WasteLog log = wasteLogRepository.findById(wasteLogId)
                .orElseThrow(() -> new RuntimeException("Waste log not found"));

        List<DonationPartner> partners = partnerRepository.findAll();

        System.out.println("=================================================");
        System.out.println("SIMULATED EMAIL SYSTEM: NOTIFYING PARTNERS");
        System.out.println("Meal: " + log.getMealSlot() + " | Date: " + log.getDate());
        System.out.println("Excess Food: " + log.getWastedKg() + " Kg available for donation.");
        System.out.println("-------------------------------------------------");
        
        for (DonationPartner partner : partners) {
            System.out.println("TO: " + partner.getEmail() + " (" + partner.getName() + ")");
            System.out.println("MESSAGE: Greetings! We have " + log.getWastedKg() + 
                               "kg of surplus food from our hostel. Please collect if possible.");
        }
        System.out.println("=================================================");

        log.setDonationStatus("NOTIFIED");
        wasteLogRepository.save(log);
    }
}
