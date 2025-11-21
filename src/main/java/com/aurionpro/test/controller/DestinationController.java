package com.aurionpro.test.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aurionpro.test.dto.DestinationDto;
import com.aurionpro.test.service.IDestinationService;

@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    private final IDestinationService destinationService;

    public DestinationController(IDestinationService destinationService) {
        this.destinationService = destinationService;
    }

    /**
     * Fetches all destinations. Accessible publicly.
     */
    @GetMapping
    public ResponseEntity<List<DestinationDto>> getAllDestinations() {
        return ResponseEntity.ok(destinationService.getAllDestinations());
    }

    /**
     * Fetches a single destination by its ID. Accessible publicly.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DestinationDto> getDestinationById(@PathVariable(name = "id") long id) {
        return ResponseEntity.ok(destinationService.getDestinationById(id));
    }
}