package com.hostel.foodwaste.controller;

import com.hostel.foodwaste.model.AttendanceLog;
import com.hostel.foodwaste.model.Hostel;
import com.hostel.foodwaste.model.WasteLog;
import com.hostel.foodwaste.repository.HostelRepository;
import com.hostel.foodwaste.service.AttendanceService;
import com.hostel.foodwaste.service.DonationService;
import com.hostel.foodwaste.service.WasteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private DonationService donationService;

    @Autowired
    private WasteService wasteService;

    @Autowired
    private HostelRepository hostelRepository;

    @Autowired
    private com.hostel.foodwaste.repository.DonationPartnerRepository donationPartnerRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Fetch real data for dashboard from services
        // In a real app, we'd get hostelId from user session
        List<WasteLog> latestLogs = wasteService.getWasteLogsListByDateRange(1L, LocalDate.now().minusDays(7), LocalDate.now());
        model.addAttribute("recentLogs", latestLogs);
        return "admin/dashboard";
    }

    @PostMapping("/notify-ngo/{id}")
    public String notifyNgo(@PathVariable Long id) {
        donationService.notifyPartners(id);
        return "redirect:/admin/dashboard?notified";
    }

    @GetMapping("/partners")
    public String partners(Model model) {
        model.addAttribute("partners", donationPartnerRepository.findAll());
        return "admin/partners";
    }

    @GetMapping("/attendance")
    public String attendanceForm(Model model) {
        model.addAttribute("attendance", new AttendanceLog());
        return "admin/attendance";
    }

    @PostMapping("/attendance")
    public String saveAttendance(AttendanceLog attendance, Model model) {
        attendance.setDate(LocalDate.now());
        
        // Ensure hostel is set so save doesn't fail
        if (attendance.getHostel() == null) {
            Hostel fallback = hostelRepository.findById(1L).orElse(null);
            attendance.setHostel(fallback);
        }
        
        attendanceService.saveAttendance(attendance);
        return "redirect:/admin/dashboard?success";
    }

    @GetMapping("/calendar")
    public String calendar(Model model) {
        return "admin/calendar";
    }
}
