//package com.aurionpro.test.mapper;
//
//import com.aurionpro.test.dto.TripDto;
//import com.aurionpro.test.entity.Trip;
//
//public class TripMapper {
//
//    public static TripDto mapToTripDto(Trip trip) {
//        TripDto tripDto = new TripDto();
//        tripDto.setId(trip.getId());
//        tripDto.setDestination(trip.getDestination());
//        tripDto.setStartDate(trip.getStartDate());
//        tripDto.setEndDate(trip.getEndDate());
//        tripDto.setCaption(trip.getCaption());
//        tripDto.setRating(trip.getRating());
//        tripDto.setImageUrl(trip.getImageUrl());
//        tripDto.setHighlights(trip.getHighlights());
//        tripDto.setStatus(trip.getStatus());
//        tripDto.setFeatured(trip.isFeatured());
//        tripDto.setTravellerName(trip.getUser().getName());
//        tripDto.setUserId(trip.getUser().getId());
//        return tripDto;
//    }
//
//    public static Trip mapToTrip(TripDto tripDto) {
//        Trip trip = new Trip();
//        trip.setId(tripDto.getId());
//        trip.setDestination(tripDto.getDestination());
//        trip.setStartDate(tripDto.getStartDate());
//        trip.setEndDate(tripDto.getEndDate());
//        trip.setCaption(tripDto.getCaption());
//        trip.setRating(tripDto.getRating());
//        trip.setImageUrl(tripDto.getImageUrl());
//        trip.setHighlights(tripDto.getHighlights());
//        trip.setStatus(tripDto.getStatus());
//        trip.setFeatured(tripDto.isFeatured());
//        return trip;
//    }
//}


package com.aurionpro.test.mapper;

import com.aurionpro.test.dto.TripDto;
import com.aurionpro.test.entity.Trip;

public class TripMapper {

    public static TripDto mapToTripDto(Trip trip) {
        TripDto tripDto = new TripDto();
        tripDto.setId(trip.getId());
        
        // --- NEW MAPPING LOGIC ---
        if (trip.getDestination() != null) {
            tripDto.setDestinationId(trip.getDestination().getId());
            tripDto.setDestinationName(trip.getDestination().getName());
        }
        // --- END NEW MAPPING LOGIC ---

        tripDto.setStartDate(trip.getStartDate());
        tripDto.setEndDate(trip.getEndDate());
        tripDto.setCaption(trip.getCaption());
        tripDto.setRating(trip.getRating());
        tripDto.setImageUrl(trip.getImageUrl());
        tripDto.setHighlights(trip.getHighlights());
        tripDto.setStatus(trip.getStatus());
        tripDto.setFeatured(trip.isFeatured());
        
        if (trip.getUser() != null) {
            tripDto.setTravellerName(trip.getUser().getName());
            tripDto.setUserId(trip.getUser().getId());
        }
        return tripDto;
    }

    public static Trip mapToTrip(TripDto tripDto) {
        Trip trip = new Trip();
        // NOTE: We do NOT map the destination object here.
        // This must be handled in the service layer by fetching the Destination entity.
        trip.setId(tripDto.getId());
        trip.setStartDate(tripDto.getStartDate());
        trip.setEndDate(tripDto.getEndDate());
        trip.setCaption(tripDto.getCaption());
        trip.setRating(tripDto.getRating());
        trip.setImageUrl(tripDto.getImageUrl());
        trip.setHighlights(tripDto.getHighlights());
        trip.setStatus(tripDto.getStatus());
        trip.setFeatured(tripDto.isFeatured());
        return trip;
    }
}