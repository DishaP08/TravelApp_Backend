package com.aurionpro.test.dto;


import lombok.Data;
import java.util.Map;

@Data
public class AdminDashboardDto {

    private long totalUsers;
    private long totalTrips;
    private long pendingTrips;
    private long approvedTrips;
    private long rejectedTrips;
    private long featuredTrips;
    private Map<String, Long> tripsByCategory;
}