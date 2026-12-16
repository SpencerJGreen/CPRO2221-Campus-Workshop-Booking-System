package com.example.CPRO2221_Campus_Workshop_Booking_System.booking;

import com.example.CPRO2221_Campus_Workshop_Booking_System.security.CurrentAppUser;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BookingController {
    private final BookingService bookingService;
    private final CurrentAppUser currentAppUser;

    public BookingController(BookingService bookingService, CurrentAppUser currentAppUser) {
        this.bookingService = bookingService;
        this.currentAppUser = currentAppUser;
    }

    //    Controller tries to book workshop and redirects back to the workshop details page. Flashes an error if an error is encountered.
    @PostMapping("/workshops/{workshopId}/book")
    public String bookWorkshop(@PathVariable("workshopId") Long workshopId,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        try {
            Booking booking = bookingService.bookWorkshop(
                    workshopId,
                    currentAppUser.id(authentication)
            );
            redirectAttributes.addFlashAttribute("message",
                    "Workshop booked.");
        } catch (BookingRuleException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/workshops/" + workshopId;
    }
}
