package com.aurionpro.test.dto;

import lombok.Data;
import java.util.Map;

@Data
public class TravellerDashboardDto {

    private long totalTrips;
    private long featuredTrips;
    private Map<String, Long> tripsByCategory;
    
}