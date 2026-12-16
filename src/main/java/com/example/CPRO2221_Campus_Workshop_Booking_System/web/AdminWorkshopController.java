package com.example.CPRO2221_Campus_Workshop_Booking_System.web;


import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/workshops")
public class AdminWorkshopController {
    private final WorkshopService workshopService;

    public AdminWorkshopController(WorkshopService workshopService) {
        this.workshopService = workshopService;
    }

    @GetMapping
    public String showWorkshops(Model model) {
        model.addAttribute("workshops", workshopService.findAll());
        return "admin/workshops/list";
    }
    
}
