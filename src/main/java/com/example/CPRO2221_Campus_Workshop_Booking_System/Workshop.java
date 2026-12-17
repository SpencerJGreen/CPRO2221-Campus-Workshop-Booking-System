package com.example.CPRO2221_Campus_Workshop_Booking_System;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

// Declaring class as an entity and specifying a database table to map to this entity.
@Entity
@Table(name = "workshop")
public class Workshop {

//    indicating ID and GeneratedValue for SQL
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private String presenter;

    @Column(name = "duration_minutes", nullable=false)
    private Integer durationMinutes;

    @Column(nullable = false)
    private Integer capacity;

    @Column(name = "start_time", nullable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime startTime;

//    protected class so only Hibernate can build and fill the fields in an empty object.
    protected Workshop() { }

    public Workshop(String title, String category, String presenter, Integer durationMinutes, Integer capacity, LocalDateTime startTime) {
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.startTime = startTime;
    }

    public void changeDetails(String title, String category, String presenter, Integer durationMinutes, Integer capacity, LocalDateTime startTime) {
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.startTime = startTime;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getPresenter() {
        return presenter;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public LocalDateTime getStartTime() {return startTime; }

}

