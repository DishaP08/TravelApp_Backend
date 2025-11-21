package com.aurionpro.test.service;

import com.aurionpro.test.dto.AdminDashboardDto;
import com.aurionpro.test.dto.TravellerDashboardDto;

public interface IDashboardService {
   
    TravellerDashboardDto getTravellerDashboard();

  
    AdminDashboardDto getAdminDashboard();
}