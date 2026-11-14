package com.example.CPRO2221_Campus_Workshop_Booking_System;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {

    List<Workshop> findByCategoryIgnoreCaseOrderByTitleAsc(String category);

}
