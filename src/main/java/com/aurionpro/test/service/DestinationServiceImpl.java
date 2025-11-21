package com.aurionpro.test.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.aurionpro.test.dto.DestinationDto;
import com.aurionpro.test.entity.Destination;
import com.aurionpro.test.exception.ResourceNotFoundException;
import com.aurionpro.test.mapper.DestinationMapper;
import com.aurionpro.test.repository.DestinationRepository;

@Service
public class DestinationServiceImpl implements IDestinationService {

    private final DestinationRepository destinationRepository;

    public DestinationServiceImpl(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    @Override
    public List<DestinationDto> getAllDestinations() {
        List<Destination> destinations = destinationRepository.findAll();
        return destinations.stream().map(DestinationMapper::mapToDestinationDto).collect(Collectors.toList());
    }

    @Override
    public DestinationDto getDestinationById(long destinationId) {
        Destination destination = destinationRepository.findById(destinationId)
                .orElseThrow(() -> new ResourceNotFoundException("Destination", "id", destinationId));
        return DestinationMapper.mapToDestinationDto(destination);
    }
}