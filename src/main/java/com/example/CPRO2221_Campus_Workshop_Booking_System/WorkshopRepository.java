package com.example.CPRO2221_Campus_Workshop_Booking_System;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Extends Jpa repository to create basic CRUD queries and custom queries
public interface WorkshopRepository extends JpaRepository<Workshop, Long> {

    // Creates new query method based on method name
    List<Workshop> findByCategoryIgnoreCaseOrderByTitleAsc(String category);

}
