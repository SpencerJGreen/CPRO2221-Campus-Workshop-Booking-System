package com.example.CPRO2221_Campus_Workshop_Booking_System;

import java.time.LocalDateTime;
import java.util.Date;

// Creates a Data Transfer Object Response record
public record WorkshopResponse(Long id,
                               String title,
                               String category,
                               String presenter,
                               Integer durationMinutes,
                               Integer capacity,
                               LocalDateTime startTime) {

    // Create a Data Transfer Object based off the database's response
    public static WorkshopResponse from(Workshop workshop){
        return new WorkshopResponse(workshop.getId(),
                workshop.getTitle(),
                workshop.getCategory(),
                workshop.getPresenter(),
                workshop.getDurationMinutes(),
                workshop.getCapacity(),
                workshop.getStartTime());
    }

}
