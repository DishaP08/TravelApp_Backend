package com.aurionpro.test.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory; // ✅ Correct LoggerFactory import
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.aurionpro.test.dto.TripDto;
import com.aurionpro.test.entity.Destination;
import com.aurionpro.test.entity.Trip;
import com.aurionpro.test.entity.TripStatus;
import com.aurionpro.test.entity.User;
import com.aurionpro.test.exception.ResourceNotFoundException;
import com.aurionpro.test.exception.TravelAppAPIException;
import com.aurionpro.test.mapper.TripMapper;
import com.aurionpro.test.repository.DestinationRepository;
import com.aurionpro.test.repository.TripRepository;
import com.aurionpro.test.repository.UserRepository;

@Service
public class TripServiceImpl implements ITripService {

    private final TripRepository tripRepository;
    private final UserRepository userRepository;
    private final DestinationRepository destinationRepository;
    private static final Logger logger = LoggerFactory.getLogger(TripServiceImpl.class);

    public TripServiceImpl(TripRepository tripRepository, UserRepository userRepository,DestinationRepository destinationRepository) {
        this.tripRepository = tripRepository;
        this.userRepository = userRepository;
        this.destinationRepository = destinationRepository;
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        logger.info("--- getCurrentUser() called. Email from SecurityContext: {}", email);
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", 0)); // ID is not applicable here
    }

//    @Override
//    public TripDto createTrip(TripDto tripDto) {
//        User currentUser = getCurrentUser();
//        Trip trip = TripMapper.mapToTrip(tripDto);
//        trip.setUser(currentUser);
//        trip.setStatus(TripStatus.PENDING); // Trips are pending approval by default
//        Trip savedTrip = tripRepository.save(trip);
//        return TripMapper.mapToTripDto(savedTrip);
//    }
    

    @Override
    public TripDto createTrip(TripDto tripDto) {
        User currentUser = getCurrentUser();
        
        // Map the basic fields from DTO to entity
        Trip trip = TripMapper.mapToTrip(tripDto);
        
        // --- START OF NEW LOGIC ---
        // Fetch the Destination entity using the ID from the DTO
        Destination destination = destinationRepository.findById(tripDto.getDestinationId())
                .orElseThrow(() -> new ResourceNotFoundException("Destination", "id", tripDto.getDestinationId()));
        
        // Set the relationships
        trip.setDestination(destination);
        trip.setUser(currentUser);
        // --- END OF NEW LOGIC ---

        trip.setStatus(TripStatus.PENDING);
        Trip savedTrip = tripRepository.save(trip);
        return TripMapper.mapToTripDto(savedTrip);
    }


    @Override
    public TripDto getTripById(long tripId) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new ResourceNotFoundException("Trip", "id", tripId));
        return TripMapper.mapToTripDto(trip);
    }

    @Override
    public List<TripDto> getTripsByCurrentUser() {
        User currentUser = getCurrentUser();
        logger.info("--- getTripsByCurrentUser() called for User ID: {}, Email: {}", currentUser.getId(), currentUser.getEmail());
        List<Trip> trips = tripRepository.findByUserId(currentUser.getId());
        return trips.stream().map(TripMapper::mapToTripDto).collect(Collectors.toList());
    }

//    @Override
//    public TripDto updateTrip(long tripId, TripDto tripDto) {
//        Trip trip = tripRepository.findById(tripId)
//                .orElseThrow(() -> new ResourceNotFoundException("Trip", "id", tripId));
//        User currentUser = getCurrentUser();
//
//        if (!trip.getUser().getId().equals(currentUser.getId())) {
//            throw new TravelAppAPIException(HttpStatus.FORBIDDEN, "You are not authorized to update this trip.");
//        }
//
//        trip.setDestination(tripDto.getDestination());
//        trip.setStartDate(tripDto.getStartDate());
//        trip.setEndDate(tripDto.getEndDate());
//        trip.setCaption(tripDto.getCaption());
//        trip.setRating(tripDto.getRating());
//        trip.setImageUrl(tripDto.getImageUrl());
//        trip.setHighlights(tripDto.getHighlights());
//        trip.setStatus(TripStatus.PENDING); // Resubmit for approval on update
//
//        Trip updatedTrip = tripRepository.save(trip);
//        return TripMapper.mapToTripDto(updatedTrip);
//    }
    
    
    @Override
    public TripDto updateTrip(long tripId, TripDto tripDto) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new ResourceNotFoundException("Trip", "id", tripId));
        User currentUser = getCurrentUser();

        if (!trip.getUser().getId().equals(currentUser.getId())) {
            throw new TravelAppAPIException(HttpStatus.FORBIDDEN, "You are not authorized to update this trip.");
        }

        // --- START OF NEW LOGIC ---
        // Fetch the new Destination entity if the ID has changed
        Destination destination = destinationRepository.findById(tripDto.getDestinationId())
                .orElseThrow(() -> new ResourceNotFoundException("Destination", "id", tripDto.getDestinationId()));
        trip.setDestination(destination);
        // --- END OF NEW LOGIC ---
        
        trip.setStartDate(tripDto.getStartDate());
        trip.setEndDate(tripDto.getEndDate());
        trip.setCaption(tripDto.getCaption());
        trip.setRating(tripDto.getRating());
        trip.setImageUrl(tripDto.getImageUrl());
        trip.setHighlights(tripDto.getHighlights());
        trip.setStatus(TripStatus.PENDING); // Resubmit for approval

        Trip updatedTrip = tripRepository.save(trip);
        return TripMapper.mapToTripDto(updatedTrip);
    }
    

    @Override
    public void deleteTrip(long tripId) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new ResourceNotFoundException("Trip", "id", tripId));
        User currentUser = getCurrentUser();

        if (!trip.getUser().getId().equals(currentUser.getId())) {
            throw new TravelAppAPIException(HttpStatus.FORBIDDEN, "You are not authorized to delete this trip.");
        }
        tripRepository.delete(trip);
    }

    @Override
    public List<TripDto> getPublicFeed() {
        List<Trip> approvedTrips = tripRepository.findByStatus(TripStatus.APPROVED);
        return approvedTrips.stream().map(TripMapper::mapToTripDto).collect(Collectors.toList());
    }
    
    public List<TripDto> getAllTrips() {
     return tripRepository.findAll().stream().map(TripMapper::mapToTripDto).collect(Collectors.toList());
 }
}
