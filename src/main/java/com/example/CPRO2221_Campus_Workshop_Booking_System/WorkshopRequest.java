package com.example.CPRO2221_Campus_Workshop_Booking_System;

import java.time.LocalDateTime;
import java.util.Date;

// Creates a Data Transfer Object Request record
public record WorkshopRequest(String title,
                              String category,
                              String presenter,
                              Integer durationMinutes,
                              Integer capacity,
                              LocalDateTime startTime) {
}
