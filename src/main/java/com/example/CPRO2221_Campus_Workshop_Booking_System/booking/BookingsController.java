package com.example.CPRO2221_Campus_Workshop_Booking_System.booking;

import com.example.CPRO2221_Campus_Workshop_Booking_System.security.CurrentAppUser;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDateTime;

@Controller
public class BookingsController {
    private final BookingService bookingService;
    private final CurrentAppUser currentAppUser;

    public BookingsController(BookingService bookingService, CurrentAppUser currentAppUser) {
        this.bookingService = bookingService;
        this.currentAppUser = currentAppUser;
    }

    LocalDateTime today = LocalDateTime.now();

    @GetMapping("/bookings")
    public String showBookings(Authentication authentication, Model model){
        Long appUserId = currentAppUser.id(authentication);
        model.addAttribute("bookings", bookingService.getBookingsForAppUser(appUserId));
        model.addAttribute("today", today);
        return "bookings/list";
    }

    @PostMapping("/bookings/{bookingId}/cancel")
    public String cancelBooking(@PathVariable("bookingId") Long bookingId,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {
            bookingService.cancelBooking(bookingId, currentAppUser.id(authentication));
            redirectAttributes.addFlashAttribute("message", "Booking canceled. Thank You!");
            return "redirect:/bookings";
    }
}
