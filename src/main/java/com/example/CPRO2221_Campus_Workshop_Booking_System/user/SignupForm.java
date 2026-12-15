package com.example.CPRO2221_Campus_Workshop_Booking_System.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupForm(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Email @Size(max = 120) String email,
        @NotBlank @Size(min = 8) String password,
        @NotBlank String confirmPassword
        ) { }
