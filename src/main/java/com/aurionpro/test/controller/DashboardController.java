package com.aurionpro.test.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aurionpro.test.dto.AdminDashboardDto;
import com.aurionpro.test.dto.TravellerDashboardDto;
import com.aurionpro.test.service.IDashboardService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final IDashboardService dashboardService;

    public DashboardController(IDashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    
    @GetMapping("/traveller")
    @PreAuthorize("hasRole('TRAVELLER')")
    public ResponseEntity<TravellerDashboardDto> getTravellerDashboard() {
        return ResponseEntity.ok(dashboardService.getTravellerDashboard());
    }

    
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AdminDashboardDto> getAdminDashboard() {
        return ResponseEntity.ok(dashboardService.getAdminDashboard());
    }
    
//    @GetMapping("/traveller")
//    @PreAuthorize("hasRole('TRAVELLER')")
//    public ResponseEntity<TravellerDashboardDto> getTravellerDashboard() {
//        return ResponseEntity.ok(dashboardService.getTravellerDashboard());
//    }
}