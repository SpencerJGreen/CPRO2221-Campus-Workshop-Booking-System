package com.example.CPRO2221_Campus_Workshop_Booking_System.common;

import com.example.CPRO2221_Campus_Workshop_Booking_System.security.CurrentAppUser;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class NavigationModelAdvice {

    private final CurrentAppUser currentAppUser;

    public NavigationModelAdvice(CurrentAppUser currentAppUser) {
        this.currentAppUser = currentAppUser;
    }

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

    @ModelAttribute("currentStudent")
    public String currentStudent(Authentication authentication) {
        return authentication != null ? currentAppUser.name(authentication) : null;
    }

}
