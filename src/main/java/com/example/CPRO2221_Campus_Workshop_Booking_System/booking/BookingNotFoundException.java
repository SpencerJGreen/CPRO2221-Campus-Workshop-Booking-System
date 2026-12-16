package com.example.CPRO2221_Campus_Workshop_Booking_System.booking;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class BookingNotFoundException extends RuntimeException {
    public BookingNotFoundException(Long id) {
        super("No booking with id" + id + "for this member.");
    }
}
