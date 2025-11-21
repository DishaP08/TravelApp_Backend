package com.aurionpro.test.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.aurionpro.test.entity.Trip;
import com.aurionpro.test.entity.TripStatus;

public interface TripRepository extends JpaRepository<Trip, Long> {
    List<Trip> findByUserId(long userId);
    List<Trip> findByStatus(TripStatus status);
    List<Trip> findByStatusAndFeatured(TripStatus status, boolean featured);
    
 
     
    long countByUserId(long userId);

   
    long countByUserIdAndFeatured(long userId, boolean featured);

    long countByStatus(TripStatus status);
    
    @Query("SELECT new map(d.category as category, COUNT(t) as count) " +
            "FROM Trip t JOIN t.destination d " +
            "WHERE t.user.id = :userId " +
            "GROUP BY d.category")
     List<Map<String, Object>> countTripsByCategoryForUser(@Param("userId") Long userId);
}