package com.example.CPRO2221_Campus_Workshop_Booking_System.web;

import com.example.CPRO2221_Campus_Workshop_Booking_System.Workshop;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopResponse;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class WorkshopController {
    private final WorkshopService workshops;

    // Inject service into the controller
    public WorkshopController(WorkshopService workshops) {
        this.workshops = workshops;

    }
    // Default page as workshop list
//    @GetMapping("/")
//    public String home() {
//        return "redirect:/workshops";
//    }

    @GetMapping("/workshops")
    public String list(Model model) {
        model.addAttribute("workshops", workshops.findAll());
        return  "workshops/list";
    }
}
