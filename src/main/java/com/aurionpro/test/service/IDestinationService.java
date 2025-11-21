package com.aurionpro.test.service;

import java.util.List;

import com.aurionpro.test.dto.DestinationDto;

public interface IDestinationService {

    List<DestinationDto> getAllDestinations();

    DestinationDto getDestinationById(long destinationId);
}
