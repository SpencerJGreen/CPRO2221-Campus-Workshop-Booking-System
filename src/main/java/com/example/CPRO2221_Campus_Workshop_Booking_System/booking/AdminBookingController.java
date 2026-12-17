package com.example.CPRO2221_Campus_Workshop_Booking_System.booking;

import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class AdminBookingController {
    private final BookingService bookingService;
    private final WorkshopService workshopService;

    public AdminBookingController(BookingService bookingService, WorkshopService workshopService) {
        this.bookingService = bookingService;
        this.workshopService = workshopService;
    }

    // Get all registrations for a workshop
    @GetMapping("/admin/workshops/{id}/registrations")
    public String showAllRegistrations(@PathVariable Long id, Model model) {
        model.addAttribute("registrations", bookingService.getAllBookingsByWorkshop(id));
        model.addAttribute("workshop", workshopService.findById(id));
        return "admin/workshops/registrations";
    }

}
