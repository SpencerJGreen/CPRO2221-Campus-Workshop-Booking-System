package com.example.CPRO2221_Campus_Workshop_Booking_System.user;

import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Controller
public class SignupController {
    private final AppUserService users;

    public SignupController(AppUserService users) {
        this.users = users;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/signup")
    public String showForm(Model model) {
        model.addAttribute("signupForm", new SignupForm("", "", "", ""));
        return "auth/signup";
    }

    @PostMapping("/signup")
    public String register(
            @Valid @ModelAttribute("signupForm") SignupForm form,
            BindingResult errors) {
        if (errors.hasErrors()) {
            return "auth/signup";
        }

        if (!form.password().equals(form.confirmPassword())) {
            errors.rejectValue("confirmPassword", "password.mismatch",
                    "The passwords must match.");
        }

        if (form.password().getBytes(StandardCharsets.UTF_8).length < 8) {
            errors.rejectValue("password", "password.tooShort",
                    "Use a longer password");
        }

        if (form.name().strip().length() > 100) {
            errors.rejectValue("name", "name.tooLong",
                    "Use a shorter username.");
        }

        String email = form.email().strip().toLowerCase(Locale.ROOT);
        if (email.length() > 120) {
            errors.rejectValue("email", "email.tooLong",
                    "Use a shorter email address.");
        }

        if (errors.hasErrors()) {
            return "auth/signup";
        }

        if (users.emailExists(email)) {
            errors.rejectValue("email", "email.duplicate",
                    "That email is already registered.");
            return "auth/signup";
        }

        try {
            users.register(form.name().strip(), email, form.password());
        } catch (DataIntegrityViolationException ex) {
            if (!users.emailExists(email)) {
                throw ex;
            }
            errors.rejectValue("email", "email.duplicate",
                    "That email is already registered.");
            return "auth/signup";
        }

        return "redirect:/login";
    }

}
