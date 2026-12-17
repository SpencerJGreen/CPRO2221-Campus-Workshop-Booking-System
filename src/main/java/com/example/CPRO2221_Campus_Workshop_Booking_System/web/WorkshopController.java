package com.example.CPRO2221_Campus_Workshop_Booking_System.web;

import com.example.CPRO2221_Campus_Workshop_Booking_System.Workshop;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopRepository;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopResponse;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopService;
import com.example.CPRO2221_Campus_Workshop_Booking_System.booking.BookingRepository;
import com.example.CPRO2221_Campus_Workshop_Booking_System.booking.BookingService;
import com.example.CPRO2221_Campus_Workshop_Booking_System.security.CurrentAppUser;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;


@Controller
public class WorkshopController {
    private final WorkshopService workshops;
    private final BookingService bookings;
    private final CurrentAppUser currentAppUser;

    // Inject service into the controller
    public WorkshopController(WorkshopService workshops, BookingService bookings, CurrentAppUser currentAppUser) {
        this.workshops = workshops;
        this.bookings = bookings;
        this.currentAppUser = currentAppUser;
    }
//    local date time of today for checking if the workshop has started.
    LocalDateTime today = LocalDateTime.now();

    @GetMapping("/workshops")
    public String list(Model model) {
        model.addAttribute("workshops", workshops);
        model.addAttribute("bookings", bookings.findAll());
        System.out.println(model);
        return  "workshops/list";
    }


    @GetMapping("/workshops/{id}")
    public String showWorkshopDetails(@PathVariable("id") Long id,
                                      Authentication authentication,
                                      Model model) {
        model.addAttribute("today", today);
        model.addAttribute("workshop", workshops.findById(id));
        model.addAttribute("seats", workshops.getAvailableSeats(id));
        model.addAttribute("alreadyBooked", bookings.alreadyBookedIt(id, currentAppUser.id(authentication)));
        return "workshops/details";
    }
}
