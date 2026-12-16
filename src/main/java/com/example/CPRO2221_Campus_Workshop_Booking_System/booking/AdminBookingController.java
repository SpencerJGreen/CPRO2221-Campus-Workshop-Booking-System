package com.example.CPRO2221_Campus_Workshop_Booking_System.booking;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminBookingController {
    private final BookingService bookingService;

    public AdminBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    /*
    Get all registrations for a workshop
    @GetMapping("/admin/registrations/{id}")
    public String showAllRegistrations(@PathVariable Long workshopId, Model model) {
        model.addAttribute("registrations", bookingService.getAllBookingsByWorkshop(workshopId))
    }
    */
}
