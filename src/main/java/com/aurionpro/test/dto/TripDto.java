package com.aurionpro.test.dto;


import java.time.LocalDate;

import com.aurionpro.test.entity.TripStatus;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TripDto {

    private Long id;

//    @NotEmpty(message = "Destination cannot be empty.")
//    private String destination;
    

    // --- NEW/UPDATED FIELDS ---
    @NotNull(message = "Destination ID cannot be null.")
    private Long destinationId; // Used for creating/updating

    private String destinationName; // Used for displaying
    // --- END NEW/UPDATED FIELDS ---

    @NotNull(message = "Start date cannot be null.")
    private LocalDate startDate;

    @NotNull(message = "End date cannot be null.")
    private LocalDate endDate;

    private String caption;

    @Min(value = 1, message = "Rating must be between 1 and 5.")
    @Max(value = 5, message = "Rating must be between 1 and 5.")
    private int rating;

    private String imageUrl;

    private String highlights;

    // These fields are typically set by the backend, not the user
    private TripStatus status;
    private boolean featured;

    // These fields are populated when fetching data for the UI
    private String travellerName;
    private Long userId;
}