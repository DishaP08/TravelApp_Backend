package com.aurionpro.test.service;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.aurionpro.test.dto.AdminDashboardDto;
import com.aurionpro.test.dto.TravellerDashboardDto;
import com.aurionpro.test.entity.DestinationCategory;
import com.aurionpro.test.entity.Trip;
import com.aurionpro.test.entity.TripStatus;
import com.aurionpro.test.entity.User;
import com.aurionpro.test.exception.ResourceNotFoundException;
import com.aurionpro.test.repository.TripRepository;
import com.aurionpro.test.repository.UserRepository;

@Service
public class DashboardServiceImpl implements IDashboardService {

    private final UserRepository userRepository;
    private final TripRepository tripRepository;

    public DashboardServiceImpl(UserRepository userRepository, TripRepository tripRepository) {
        this.userRepository = userRepository;
        this.tripRepository = tripRepository;
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", 0));
    }

//    @Override
//    public TravellerDashboardDto getTravellerDashboard() {
//        User currentUser = getCurrentUser();
//        TravellerDashboardDto dto = new TravellerDashboardDto();
//
//        dto.setTotalTrips(tripRepository.countByUserId(currentUser.getId()));
//        dto.setFeaturedTrips(tripRepository.countByUserIdAndFeatured(currentUser.getId(), true));
//
//        // Get trips by category for the current user
//        List<Trip> userTrips = tripRepository.findByUserId(currentUser.getId());
//        // Note: This requires a destination lookup. For simplicity, we'll assume a trip's destination name
//        // can be categorized. A better approach would link trips to destinations directly.
//        // This part is left as a placeholder for a more complex implementation if needed.
//        // For now, it will be empty.
//        Map<String, Long> tripsByCategory = userTrips.stream()
//            .collect(Collectors.groupingBy(
//                trip -> "UNCATEGORIZED", // Placeholder
//                Collectors.counting()
//            ));
//        dto.setTripsByCategory(tripsByCategory);
//
//        return dto;
//    }
    @Override
    public TravellerDashboardDto getTravellerDashboard() {
        User currentUser = getCurrentUser();
        TravellerDashboardDto dto = new TravellerDashboardDto();

        dto.setTotalTrips(tripRepository.countByUserId(currentUser.getId()));
        dto.setFeaturedTrips(tripRepository.countByUserIdAndFeatured(currentUser.getId(), true));

        // --- FIX: Implement real category counting ---
        Map<String, Long> tripsByCategory = tripRepository.countTripsByCategoryForUser(currentUser.getId())
                .stream()
                .collect(Collectors.toMap(
                        map -> ((DestinationCategory) map.get("category")).toString(),
                        map -> (Long) map.get("count")
                ));

        dto.setTripsByCategory(tripsByCategory);

        return dto;
    }

    @Override
    public AdminDashboardDto getAdminDashboard() {
        AdminDashboardDto dto = new AdminDashboardDto();

        dto.setTotalUsers(userRepository.count());
        dto.setTotalTrips(tripRepository.count());
        dto.setPendingTrips(tripRepository.countByStatus(TripStatus.PENDING));
        dto.setApprovedTrips(tripRepository.countByStatus(TripStatus.APPROVED));
        dto.setRejectedTrips(tripRepository.countByStatus(TripStatus.REJECTED));

        List<Trip> allTrips = tripRepository.findAll();
        long featuredCount = allTrips.stream().filter(Trip::isFeatured).count();
        dto.setFeaturedTrips(featuredCount);

        // This part is also a placeholder for the same reasons as above.
        Map<String, Long> tripsByCategory = allTrips.stream()
            .collect(Collectors.groupingBy(
                trip -> "UNCATEGORIZED", // Placeholder
                Collectors.counting()
            ));
        dto.setTripsByCategory(tripsByCategory);

        return dto;
    }
    
    
}