package com.example.CPRO2221_Campus_Workshop_Booking_System.booking;

import com.example.CPRO2221_Campus_Workshop_Booking_System.Workshop;
import com.example.CPRO2221_Campus_Workshop_Booking_System.user.AppUser;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "booking")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private AppUser appuser;

    @ManyToOne
    @JoinColumn(name = "workshop_id", nullable = false)
    private Workshop workshop;

    @Column(name = "booked_at", nullable = false)
    private LocalDateTime bookedAt;

    protected Booking() {}

    public Booking(AppUser appuser, Workshop workshop, LocalDateTime bookedAt) {
        this.appuser = appuser;
        this.workshop = workshop;
        this.bookedAt = bookedAt;
    }

    public long getId() {
        return id;
    }

    public AppUser getAppuser() {
        return appuser;
    }

    public Workshop getWorkshop() {
        return workshop;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }
}
