package com.example.CPRO2221_Campus_Workshop_Booking_System;

import jakarta.persistence.*;

@Entity
@Table(name = "workshop")
public class Workshop {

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
    private Integer DurationMinutes;

    public Workshop() {
    }

    public Workshop(Long id, String title, String category, String presenter, Integer durationMinutes) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        DurationMinutes = durationMinutes;
    }

    public Workshop(String title, String category, String presenter, Integer durationMinutes) {
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        DurationMinutes = durationMinutes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
        return DurationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        DurationMinutes = durationMinutes;
    }
}

