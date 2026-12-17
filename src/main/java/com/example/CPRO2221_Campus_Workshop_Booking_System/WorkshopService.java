package com.example.CPRO2221_Campus_Workshop_Booking_System;

import com.example.CPRO2221_Campus_Workshop_Booking_System.booking.BookingRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
@Transactional(readOnly = true)

public class WorkshopService {
    private final WorkshopRepository workshopRepository;
    private final BookingRepository bookingRepository;

    public WorkshopService(WorkshopRepository workshopRepository, BookingRepository bookingRepository) {
        this.workshopRepository = workshopRepository;
        this.bookingRepository = bookingRepository;
    }

    /*
    Response/request add workshops
    // Adding workshop (ID's are auto-generated) returns workshop in WorkshopResponse format
    @Transactional
    public WorkshopResponse add(WorkshopRequest request) {
        Workshop workshop = new Workshop(request.title(),
                request.category(),
                request.presenter(),
                request.durationMinutes(),
                request.capacity(),
                request.startTime());
        return WorkshopResponse.from(workshopRepository.save(workshop));
    }
    */

    // Returns a list of all workshops in WorkshopResponse format
    public List<WorkshopResponse> findAll() {
        return workshopRepository.findAll(Sort.by("id")).stream()
                .map(WorkshopResponse::from)
                .toList();
    }
    // Returns a workshop in WorkshopResponse format identified by ID, or null if there is no match,
    public WorkshopResponse findById(long id) {
        return workshopRepository.findById(id)
                .map(WorkshopResponse::from)
                .orElseThrow(() -> new WorkshopNotFoundException(id));
    }

    public int getAvailableSeats(Long workshopId) {
        int workshopCapacity  = findById(workshopId).capacity();
        long bookingCount = bookingRepository.countByWorkshop_Id(workshopId);
        return (int) (workshopCapacity - bookingCount);
    }

    // Returns a list of workshops matching category, ordered by title Ascending in WorkshopResponse format.
    public List<WorkshopResponse> findByCategory(String category) {
        return workshopRepository.findByCategoryIgnoreCaseOrderByTitleAsc(category).stream()
                .map(WorkshopResponse::from)
                .toList();
    }

    /*
    Response/request update workshops
    //update any workshop by id and returns in WorkshopResponse format, or returns null if the id does not exist.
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
                request.capacity(),
                request.startTime());
        return WorkshopResponse.from(workshop);
    }
    */

    // Non-DTO Workshop get
    public Workshop findWorkshop(Long id) {
        return workshopRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // Workshop form add/update
    @Transactional
    public void addWorkshop(WorkshopForm workshopForm) {
        workshopRepository.saveAndFlush(new Workshop(
                workshopForm.getTitle(),
                workshopForm.getCategory(),
                workshopForm.getPresenter(),
                workshopForm.getDurationMinutes(),
                workshopForm.getCapacity(),
                workshopForm.getStartTime()));
    }

    @Transactional
    public void updateWorkshop(Long id, WorkshopForm workshopForm) {
        Workshop workshop = workshopRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (workshopForm.getCapacity() < bookingRepository.countByWorkshop_Id(id)) {
            throw new WorkshopRuleException("Capacity cannot be less than the number currently booked.");
        }
        workshop.changeDetails(
                workshopForm.getTitle(),
                workshopForm.getCategory(),
                workshopForm.getPresenter(),
                workshopForm.getDurationMinutes(),
                workshopForm.getCapacity(),
                workshopForm.getStartTime());
        workshopRepository.saveAndFlush(workshop);
    }

    //Deletes a workshop by ID, returns null false if the workshop did not exist.
    @Transactional
    public boolean delete(long id) {
        if (!workshopRepository.existsById(id)) {
            return false;
        }
        if (bookingRepository.existsByWorkshop_Id(id)) {
            throw new WorkshopRuleException("\"" + findById(id).title()
                    + "\" has booking history, so it stays in the list.");
        }
        workshopRepository.deleteById(id);
        return true;
    }

    // New workshop delete
    @Transactional
    public void deleteWorkshop(Long id) {
        if (!workshopRepository.existsById(id)) {
            throw new WorkshopRuleException("This workshop does not exist.");
        }
        if (bookingRepository.existsByWorkshop_Id(id)) {
            throw new WorkshopRuleException("\"" + findById(id).title()
                    + "\" has booking history, so it stays in the list.");
        }
        workshopRepository.deleteById(id);
    }
}
