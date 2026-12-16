package com.example.CPRO2221_Campus_Workshop_Booking_System;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public class WorkshopForm {
    @NotBlank
    @Size(max = 100)
    private String title;

    @NotBlank
    @Size(max = 40)
    private String category;

    @NotBlank
    @Size(max = 100)
    private String presenter;

    @NotNull
    @Size(min = 15, max = 480)
    private Integer durationMinutes;

    @NotNull
    @Size(min = 1, max = 500)
    private Integer capacity;

    @NotNull
    @DateTimeFormat
    private LocalDateTime startTime;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPresenter() {
        return presenter;
    }

    public void setPresenter(String presenter) {
        this.presenter = presenter;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
}
