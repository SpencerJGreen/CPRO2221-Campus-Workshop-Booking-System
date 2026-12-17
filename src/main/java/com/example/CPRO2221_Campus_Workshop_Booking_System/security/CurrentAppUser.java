package com.example.CPRO2221_Campus_Workshop_Booking_System.security;

import com.example.CPRO2221_Campus_Workshop_Booking_System.user.AppUser;
import com.example.CPRO2221_Campus_Workshop_Booking_System.user.AppUserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;


@Component
public class CurrentAppUser {

    private final AppUserRepository appUserRepository;

    public CurrentAppUser(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    //    Identifies the current user by ID, so that the user can be tied to each booking in BookingController.
    public Long id(Authentication authentication) {
        String email = authentication.getName();
        return appUserRepository.findByEmailIgnoreCase(email)
                .map(AppUser::getId)
                .orElseThrow(() -> new IllegalStateException("No member for " + email));
    }

    // Finds the current user's username
    public String name(Authentication authentication) {
        String email = authentication.getName();
        return appUserRepository.findByEmailIgnoreCase(email)
                .map(AppUser::getFullName)
                .orElseThrow(() -> new IllegalStateException("No member for " + email));
    }
}
