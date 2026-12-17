package com.example.CPRO2221_Campus_Workshop_Booking_System;

import jakarta.validation.constraints.*;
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
    @Min(15)
    @Max(480)
    private Integer durationMinutes;

    @NotNull
    @Min(1)
    @Max(500)
    private Integer capacity;

    // DateTime format: https://stackoverflow.com/questions/59688532/proper-thymeleaf-input-form-to-store-localdatetime
    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime startTime;

    public WorkshopForm() {

    }

    public WorkshopForm(String title, String category, String presenter, Integer durationMinutes, Integer capacity, LocalDateTime startTime) {
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.startTime = startTime;
    }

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
