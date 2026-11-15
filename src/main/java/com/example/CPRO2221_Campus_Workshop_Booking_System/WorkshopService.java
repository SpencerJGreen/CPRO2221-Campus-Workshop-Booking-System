package com.example.CPRO2221_Campus_Workshop_Booking_System;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Transactional(readOnly = true)

public class WorkshopService {
    private final WorkshopRepository workshopRepository;

    public WorkshopService(WorkshopRepository workshopRepository) { this.workshopRepository = workshopRepository; }

    //add
    @Transactional
    public WorkshopResponse add(WorkshopRequest request) {
        Workshop workshop = new Workshop(request.title(),
                request.category(),
                request.presenter(),
                request.durationMinutes(),
                request.capacity());
        return WorkshopResponse.from(workshopRepository.save(workshop));
    }

    //findall
    public List<WorkshopResponse> findAll() {
        return workshopRepository.findAll(Sort.by("id")).stream()
                .map(WorkshopResponse::from)
                .toList();
    }
    //findbyid
    public WorkshopResponse findById(long id) {
        return workshopRepository.findById(id)
                .map(WorkshopResponse::from)
                .orElse(null);
    }

    //findbycategory
    public List<WorkshopResponse> findByCategory(String category) {
        return workshopRepository.findByCategoryIgnoreCaseOrderByTitleAsc(category).stream()
                .map(WorkshopResponse::from)
                .toList();
    }

    //update
    @Transactional
    public WorkshopResponse update(long id, WorkshopRequest request) {
        Workshop workshop = workshopRepository.findById(id).orElse(null);
        if (workshop == null) {
            return null;
        }
        workshop.changeDetails(request.title(),
                request.category(),
                request.presenter(),
                request.durationMinutes(),
                request.capacity());
        return WorkshopResponse.from(workshop);
    }

    //delete
    @Transactional
    public boolean delete(long id) {
        if (!workshopRepository.existsById(id)) {
            return false;
        }
        workshopRepository.deleteById(id);
        return true;
    }
}
