package com.aurionpro.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aurionpro.test.entity.Destination;

public interface DestinationRepository extends JpaRepository<Destination, Long> {


     
    Boolean existsByNameAndCountry(String name, String country);
}