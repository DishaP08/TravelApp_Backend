package com.aurionpro.test.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aurionpro.test.dto.TripDto;
import com.aurionpro.test.service.ITripService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class TripController {

    private final ITripService tripService;

    public TripController(ITripService tripService) {
        this.tripService = tripService;
    }

    /**
     * Creates a new trip. Accessible only by authenticated travellers.
     */
    
    
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/trips/all")
    public ResponseEntity<List<TripDto>> getAllTripsForAdmin() {
    return ResponseEntity.ok(tripService.getAllTrips()); // You'd need to create this method in ITripService and TripServiceImpl
    }
    
    @PreAuthorize("hasRole('TRAVELLER')")
    @PostMapping("/trips")
    public ResponseEntity<TripDto> createTrip(@Valid @RequestBody TripDto tripDto) {
        return new ResponseEntity<>(tripService.createTrip(tripDto), HttpStatus.CREATED);
    }

    /**
     * Fetches the public feed of approved trips. Accessible by anyone.
     */
    @GetMapping("/feed")
    public ResponseEntity<List<TripDto>> getPublicFeed() {
        return ResponseEntity.ok(tripService.getPublicFeed());
    }
    
    /**
     * Fetches all trips for the currently authenticated user.
     */
    @PreAuthorize("hasRole('TRAVELLER')")
    @GetMapping("/trips/my-trips")
    public ResponseEntity<List<TripDto>> getTripsByCurrentUser() {
        return ResponseEntity.ok(tripService.getTripsByCurrentUser());
    }

    /**
     * Fetches a single trip by its ID. Accessible by any authenticated user.
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/trips/{id}")
    public ResponseEntity<TripDto> getTripById(@PathVariable(name = "id") long id) {
        return ResponseEntity.ok(tripService.getTripById(id));
    }

    /**
     * Updates an existing trip. Only the owner of the trip can update it.
     */
    @PreAuthorize("hasRole('TRAVELLER')")
    @PutMapping("/trips/{id}")
    public ResponseEntity<TripDto> updateTrip(@PathVariable(name = "id") long id, @Valid @RequestBody TripDto tripDto) {
        TripDto updatedTrip = tripService.updateTrip(id, tripDto);
        return ResponseEntity.ok(updatedTrip);
    }

    /**
     * Deletes a trip. Only the owner of the trip can delete it.
     */
    @PreAuthorize("hasRole('TRAVELLER')")
    @DeleteMapping("/trips/{id}")
    public ResponseEntity<String> deleteTrip(@PathVariable(name = "id") long id) {
        tripService.deleteTrip(id);
        return ResponseEntity.ok("Trip deleted successfully.");
    }
}