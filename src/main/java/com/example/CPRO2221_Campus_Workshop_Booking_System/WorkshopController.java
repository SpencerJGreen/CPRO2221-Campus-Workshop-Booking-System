package com.example.CPRO2221_Campus_Workshop_Booking_System;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Mark as Controller for Spring
// Maps request mapping for this controller
// @RestController (Commented out, this controller is replaced by web.WorkshopController)
@RequestMapping("/workshops")
public class WorkshopController {
    // Initialize workshop service
    private final WorkshopService service;

    // Injection of workshop service
    public WorkshopController(WorkshopService service) {
        this.service = service;
    }

    /*
    // Posts a new workshop
    @PostMapping
    public ResponseEntity<WorkshopResponse> addWorkshop(@RequestBody WorkshopRequest request) {
        // Attempt to add a new workshop
        WorkshopResponse savedWorkshop = service.add(request);

        // Returns 201; Record created
        return ResponseEntity.status(HttpStatus.CREATED).body(savedWorkshop);
    }
    */

    // Gets all workshops, or gets workshops by category
    @GetMapping
    public List<WorkshopResponse> getWorkshops(@RequestParam(required = false) String category) {
        // If category query string is not present
        if (category == null) {
            // Search for all workshops
            return service.findAll();
        } else {
            // Search by query string category
            return service.findByCategory(category);
        }
    }

    // Gets a workshop by Id
    @GetMapping("/{id}")
    public ResponseEntity<WorkshopResponse> getWorkshop(@PathVariable long id) {
        // Attempt to get the specified record
        WorkshopResponse workshop = service.findById(id);

        // If workshop is not found
        if (workshop == null) {
            // Returns 404; No record found
            return ResponseEntity.notFound().build();
        }

        // Returns 200; Record found
        return  ResponseEntity.ok(workshop);
    }

    /*
    // Puts updated workshop by Id
    @PutMapping("/{id}")
    public ResponseEntity<WorkshopResponse> updateWorkshop(@PathVariable long id,
                                                           @RequestBody WorkshopRequest request) {
        // Attempt to update the specified workshop
        WorkshopResponse updatedWorkshop = service.update(id, request);

        // If workshop is not found
        if (updatedWorkshop == null) {
            // Returns 404; No record found
            return ResponseEntity.notFound().build();
        }

        // Returns 200; Record updated
        return ResponseEntity.ok(updatedWorkshop);
    }
    */


    // Deletes a record by Id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkshop(@PathVariable long id) {
        // Attempt to delete the specified record
        boolean removedWorkshop = service.delete(id);

        // If deletion is successful
        if (removedWorkshop) {
            // Returns 204; No content body
            return ResponseEntity.noContent().build();
        }

        // Returns 404; No record found
        return ResponseEntity.notFound().build();
    }

}
