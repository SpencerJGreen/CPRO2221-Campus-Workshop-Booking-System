package com.example.CPRO2221_Campus_Workshop_Booking_System;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workshops")
public class WorkshopController {

    private WorkshopService service;

    public WorkshopController(WorkshopService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<WorkshopResponse> addWorkshop(@RequestBody WorkshopRequest request) {
        WorkshopResponse savedWorkshop = service.add(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedWorkshop);
    }

    @GetMapping
    public List<WorkshopResponse> getWorkshops(@RequestParam(required = false) String category) {
        if (category == null) {
            return service.findAll();
        } else {
            return service.findByCategory(category);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkshopResponse> getWorkshop(@PathVariable long id) {
        WorkshopResponse workshop = service.findById(id);

        if (workshop == null) {
            return ResponseEntity.notFound().build();
        }

        return  ResponseEntity.ok(workshop);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkshopResponse> updateWorkshop(@PathVariable long id,
                                                           @RequestBody WorkshopRequest request) {
        WorkshopResponse updatedWorkshop = service.update(id, request);

        if (updatedWorkshop == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedWorkshop);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkshop(@PathVariable long id) {
        boolean removedWorkshop = service.delete(id);

        if (removedWorkshop) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

}
