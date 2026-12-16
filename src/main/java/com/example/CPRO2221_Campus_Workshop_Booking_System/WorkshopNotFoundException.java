package com.example.CPRO2221_Campus_Workshop_Booking_System;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class WorkshopNotFoundException extends RuntimeException {
    public WorkshopNotFoundException(Long id) {
        super("No workshop with id " + id);
    }
}
