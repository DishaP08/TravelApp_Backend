package com.aurionpro.test.service;

import java.util.List;

import com.aurionpro.test.dto.DestinationDto;
import com.aurionpro.test.dto.TripDto;

public interface IAdminService {

    
    // Trip Moderation
    List<TripDto> getPendingTrips();
    TripDto approveTrip(long tripId);
    TripDto rejectTrip(long tripId);
    TripDto featureTrip(long tripId, boolean feature);

    // Destination Management
    DestinationDto createDestination(DestinationDto destinationDto);
    DestinationDto updateDestination(long destinationId, DestinationDto destinationDto);
    void deleteDestination(long destinationId);
}
