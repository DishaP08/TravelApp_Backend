package com.aurionpro.test.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.aurionpro.test.dto.DestinationDto;
import com.aurionpro.test.dto.TripDto;
import com.aurionpro.test.entity.Destination;
import com.aurionpro.test.entity.Trip;
import com.aurionpro.test.entity.TripStatus;
import com.aurionpro.test.exception.ResourceNotFoundException;
import com.aurionpro.test.exception.TravelAppAPIException;
import com.aurionpro.test.mapper.DestinationMapper;
import com.aurionpro.test.mapper.TripMapper;
import com.aurionpro.test.repository.DestinationRepository;
import com.aurionpro.test.repository.TripRepository;

@Service
public class AdminServiceImpl implements IAdminService {

    private final TripRepository tripRepository;
    private final DestinationRepository destinationRepository;

    public AdminServiceImpl(TripRepository tripRepository, DestinationRepository destinationRepository) {
        this.tripRepository = tripRepository;
        this.destinationRepository = destinationRepository;
    }

    @Override
    public List<TripDto> getPendingTrips() {
        List<Trip> pendingTrips = tripRepository.findByStatus(TripStatus.PENDING);
        return pendingTrips.stream().map(TripMapper::mapToTripDto).collect(Collectors.toList());
    }

    @Override
    public TripDto approveTrip(long tripId) {
        Trip trip = tripRepository.findById(tripId).orElseThrow(() -> new ResourceNotFoundException("Trip", "id", tripId));
        trip.setStatus(TripStatus.APPROVED);
        Trip updatedTrip = tripRepository.save(trip);
        return TripMapper.mapToTripDto(updatedTrip);
    }

    @Override
    public TripDto rejectTrip(long tripId) {
        Trip trip = tripRepository.findById(tripId).orElseThrow(() -> new ResourceNotFoundException("Trip", "id", tripId));
        trip.setStatus(TripStatus.REJECTED);
        Trip updatedTrip = tripRepository.save(trip);
        return TripMapper.mapToTripDto(updatedTrip);
    }

    @Override
    public TripDto featureTrip(long tripId, boolean feature) {
        Trip trip = tripRepository.findById(tripId).orElseThrow(() -> new ResourceNotFoundException("Trip", "id", tripId));
        if (trip.getStatus() != TripStatus.APPROVED && feature) {
            throw new TravelAppAPIException(HttpStatus.BAD_REQUEST, "Only approved trips can be featured.");
        }
        trip.setFeatured(feature);
        Trip updatedTrip = tripRepository.save(trip);
        return TripMapper.mapToTripDto(updatedTrip);
    }

    @Override
    public DestinationDto createDestination(DestinationDto destinationDto) {
        if (destinationRepository.existsByNameAndCountry(destinationDto.getName(), destinationDto.getCountry())) {
            throw new TravelAppAPIException(HttpStatus.BAD_REQUEST, "This destination already exists.");
        }
        Destination destination = DestinationMapper.mapToDestination(destinationDto);
        Destination savedDestination = destinationRepository.save(destination);
        return DestinationMapper.mapToDestinationDto(savedDestination);
    }

    @Override
    public DestinationDto updateDestination(long destinationId, DestinationDto destinationDto) {
        Destination destination = destinationRepository.findById(destinationId)
                .orElseThrow(() -> new ResourceNotFoundException("Destination", "id", destinationId));
        destination.setName(destinationDto.getName());
        destination.setCountry(destinationDto.getCountry());
        destination.setCategory(destinationDto.getCategory());
        destination.setDescription(destinationDto.getDescription());
        destination.setImageUrl(destinationDto.getImageUrl());
        destination.setBestTimeToVisit(destinationDto.getBestTimeToVisit());
        destination.setHighlights(destinationDto.getHighlights());
        Destination updatedDestination = destinationRepository.save(destination);
        return DestinationMapper.mapToDestinationDto(updatedDestination);
    }

    @Override
    public void deleteDestination(long destinationId) {
        Destination destination = destinationRepository.findById(destinationId)
                .orElseThrow(() -> new ResourceNotFoundException("Destination", "id", destinationId));
        destinationRepository.delete(destination);
    }
}