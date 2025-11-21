package com.aurionpro.test.service;

import java.util.List;

import com.aurionpro.test.dto.TripDto;

public interface ITripService {
	 /**
     * Creates a new trip for the currently authenticated user.
     * @param tripDto DTO containing trip details.
     * @return The created TripDto.
     */
    TripDto createTrip(TripDto tripDto);

    /**
     * Retrieves a single trip by its ID.
     * @param tripId The ID of the trip.
     * @return The found TripDto.
     */
    TripDto getTripById(long tripId);

    /**
     * Retrieves all trips for the currently authenticated user.
     * @return A list of TripDtos.
     */
    List<TripDto> getTripsByCurrentUser();

    /**
     * Updates an existing trip belonging to the current user.
     * @param tripId The ID of the trip to update.
     * @param tripDto DTO with updated information.
     * @return The updated TripDto.
     */
    TripDto updateTrip(long tripId, TripDto tripDto);

    /**
     * Deletes a trip belonging to the current user.
     * @param tripId The ID of the trip to delete.
     */
    void deleteTrip(long tripId);

    /**
     * Retrieves all approved trips for the public feed.
     * @return A list of approved TripDtos.
     */
    List<TripDto> getPublicFeed();
    
    List<TripDto> getAllTrips();
}