package com.example.CPRO2221_Campus_Workshop_Booking_System.web;

import com.example.CPRO2221_Campus_Workshop_Booking_System.Workshop;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopRepository;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopResponse;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopService;
import com.example.CPRO2221_Campus_Workshop_Booking_System.booking.BookingRepository;
import com.example.CPRO2221_Campus_Workshop_Booking_System.booking.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class WorkshopController {
    private final WorkshopService workshops;
    private final BookingService bookings;
    private final WorkshopRepository workshopRepository;
    private final BookingRepository bookingRepository;

    // Inject service into the controller
    public WorkshopController(WorkshopService workshops, WorkshopRepository workshopRepository, BookingService bookings, BookingRepository bookingRepository) {
        this.workshops = workshops;
        this.workshopRepository = workshopRepository;
        this.bookings = bookings;
        this.bookingRepository = bookingRepository;
    }
    // Default page as workshop list
//    @GetMapping("/")
//    public String home() {
//        return "redirect:/workshops";
//    }

    public class SeatsCalc {
        public int availableSeats(long id){
            return workshops.getAvailableSeats(id);
        }
    }




    @GetMapping("/workshops")
    public String list(Model model) {
        model.addAttribute("seatsCalc", new SeatsCalc());
//        model.addAttribute("test", new workshops());
        model.addAttribute("workshops", workshops.findAll());
        model.addAttribute("bookings", bookings.findAll());
        System.out.println(model);
        return  "workshops/list";
    }

    @GetMapping("/workshops/{id}")
    public String showWorkshopDetails(@PathVariable("id") Long id, Model model) {
        model.addAttribute("workshop", workshops.findById(id));
        model.addAttribute("seatsCalc", new SeatsCalc());

        if (workshops.getAvailableSeats(id) == 0){
            model.addAttribute("book", "full");
        } else if (bookingRepository.existsByWorkshop_IdAndAppUser_Id())
        return "workshops/details";
    }
}
