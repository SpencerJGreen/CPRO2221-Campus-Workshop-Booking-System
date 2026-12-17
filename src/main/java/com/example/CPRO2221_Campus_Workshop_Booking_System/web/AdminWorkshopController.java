package com.example.CPRO2221_Campus_Workshop_Booking_System.web;


import com.example.CPRO2221_Campus_Workshop_Booking_System.Workshop;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopForm;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopRuleException;
import com.example.CPRO2221_Campus_Workshop_Booking_System.WorkshopService;
import com.example.CPRO2221_Campus_Workshop_Booking_System.booking.BookingService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/workshops")
public class AdminWorkshopController {
    private final WorkshopService workshopService;
    private final BookingService bookingService;

    public AdminWorkshopController(WorkshopService workshopService, BookingService bookingService) {
        this.workshopService = workshopService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public String showWorkshops(Model model) {
        model.addAttribute("workshops", workshopService);
        return "admin/workshops/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("workshopForm", new WorkshopForm());
        return "admin/workshops/form";
    }

    @PostMapping
    public String addWorkshop(@Valid @ModelAttribute("workshopForm") WorkshopForm workshopForm,
                              BindingResult errors, RedirectAttributes flash) {
        if (errors.hasErrors()) {
            return "admin/workshops/form";
        }
        try {
            workshopService.addWorkshop(workshopForm);
            flash.addFlashAttribute("message", "Workshop added to the catalogue.");
            return "redirect:/admin/workshops";
        } catch (WorkshopRuleException exception) {
            errors.rejectValue("", "workshop.rule", exception.getMessage());
            return "admin/workshop/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Workshop workshop = workshopService.findWorkshop(id);
        WorkshopForm form = new WorkshopForm(
                workshop.getTitle(),
                workshop.getCategory(),
                workshop.getPresenter(),
                workshop.getDurationMinutes(),
                workshop.getCapacity(),
                workshop.getStartTime()
        );
        model.addAttribute("workshopForm", form);
        model.addAttribute("workshopId", id);
        return "admin/workshops/form";
    }

    @PostMapping("/{id}")
    public String updateWorkshop(@PathVariable Long id,
                                 @Valid @ModelAttribute("workshopForm") WorkshopForm workshopForm,
                                 BindingResult errors, Model model, RedirectAttributes flash) {
        model.addAttribute("workshopId", id);
        if (errors.hasErrors()) {
            return "admin/workshops/form";
        }
        try {
            workshopService.updateWorkshop(id, workshopForm);
            flash.addFlashAttribute("message", "Workshop details updated.");
            return "redirect:/admin/workshops";
        } catch (WorkshopRuleException exception) {
            errors.rejectValue("", "workshop.rule", exception.getMessage());
            return "admin/workshops/form";
        }
    }

    @PostMapping("/{id}/delete")
    public String deleteWorkshop(@PathVariable Long id, RedirectAttributes flash) {
        try {
            workshopService.deleteWorkshop(id);
            flash.addFlashAttribute("message", "Book removed from the catalogue.");
        } catch (WorkshopRuleException exception) {
            flash.addFlashAttribute("message", exception.getMessage());
        }
        return "redirect:/admin/workshops";
    }

}
