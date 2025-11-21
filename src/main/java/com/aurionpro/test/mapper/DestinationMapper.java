package com.aurionpro.test.mapper;

import com.aurionpro.test.dto.DestinationDto;
import com.aurionpro.test.entity.Destination;

public class DestinationMapper {
    public static DestinationDto mapToDestinationDto(Destination destination) {
        DestinationDto dto = new DestinationDto();
        dto.setId(destination.getId());
        dto.setName(destination.getName());
        dto.setCountry(destination.getCountry());
        dto.setCategory(destination.getCategory());
        dto.setDescription(destination.getDescription());
        dto.setImageUrl(destination.getImageUrl());
        dto.setBestTimeToVisit(destination.getBestTimeToVisit());
        dto.setHighlights(destination.getHighlights());
        return dto;
    }

    public static Destination mapToDestination(DestinationDto dto) {
        Destination destination = new Destination();
        destination.setId(dto.getId());
        destination.setName(dto.getName());
        destination.setCountry(dto.getCountry());
        destination.setCategory(dto.getCategory());
        destination.setDescription(dto.getDescription());
        destination.setImageUrl(dto.getImageUrl());
        destination.setBestTimeToVisit(dto.getBestTimeToVisit());
        destination.setHighlights(dto.getHighlights());
        return destination;
    }
}