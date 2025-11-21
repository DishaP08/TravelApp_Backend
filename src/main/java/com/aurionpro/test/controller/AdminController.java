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

import com.aurionpro.test.dto.DestinationDto;
import com.aurionpro.test.dto.TripDto;
import com.aurionpro.test.service.IAdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final IAdminService adminService;

    public AdminController(IAdminService adminService) {
        this.adminService = adminService;
    }

    // --- Trip Moderation Endpoints ---

    @GetMapping("/trips/pending")
    public ResponseEntity<List<TripDto>> getPendingTrips() {
        return ResponseEntity.ok(adminService.getPendingTrips());
    }

    @PutMapping("/trips/{id}/approve")
    public ResponseEntity<TripDto> approveTrip(@PathVariable long id) {
        return ResponseEntity.ok(adminService.approveTrip(id));
    }

    @PutMapping("/trips/{id}/reject")
    public ResponseEntity<TripDto> rejectTrip(@PathVariable long id) {
        return ResponseEntity.ok(adminService.rejectTrip(id));
    }

    @PutMapping("/trips/{id}/feature")
    public ResponseEntity<TripDto> featureTrip(@PathVariable long id) {
        return ResponseEntity.ok(adminService.featureTrip(id, true));
    }

    @PutMapping("/trips/{id}/unfeature")
    public ResponseEntity<TripDto> unfeatureTrip(@PathVariable long id) {
        return ResponseEntity.ok(adminService.featureTrip(id, false));
    }

    // --- Destination Management Endpoints ---

    @PostMapping("/destinations")
    public ResponseEntity<DestinationDto> createDestination(@Valid @RequestBody DestinationDto destinationDto) {
        return new ResponseEntity<>(adminService.createDestination(destinationDto), HttpStatus.CREATED);
    }

    @PutMapping("/destinations/{id}")
    public ResponseEntity<DestinationDto> updateDestination(@PathVariable long id, @Valid @RequestBody DestinationDto destinationDto) {
        return ResponseEntity.ok(adminService.updateDestination(id, destinationDto));
    }

    @DeleteMapping("/destinations/{id}")
    public ResponseEntity<String> deleteDestination(@PathVariable long id) {
        adminService.deleteDestination(id);
        return ResponseEntity.ok("Destination deleted successfully.");
    }
}