package com.example.CPRO2221_Campus_Workshop_Booking_System.common;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class NavigationModelAdvice {

    @ModelAttribute("loggedIn")
    public boolean loggedIn(Authentication authentication) {
        return authentication != null;
    }

    @ModelAttribute("admin")
    public boolean admin(Authentication authentication) {
        return authentication != null
                && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    @ModelAttribute("currentEmail")
    public String currentEmail(Authentication authentication) {
        return authentication == null ? null : authentication.getName();
    }
}
