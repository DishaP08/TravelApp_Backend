package com.aurionpro.test.dto;

import com.aurionpro.test.entity.DestinationCategory;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DestinationDto {

    private Long id;

    @NotEmpty(message = "Destination name cannot be empty.")
    private String name;

    @NotEmpty(message = "Country name cannot be empty.")
    private String country;

    @NotNull(message = "Category cannot be null.")
    private DestinationCategory category;

    @NotEmpty(message = "Description cannot be empty.")
    private String description;

    private String imageUrl;

    private String bestTimeToVisit;

    private String highlights;
}