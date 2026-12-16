package com.example.CPRO2221_Campus_Workshop_Booking_System;

public class WorkshopNotFoundException extends RuntimeException {
    public WorkshopNotFoundException(Long id) {
        super("No workshop with id " + id);
    }
}
