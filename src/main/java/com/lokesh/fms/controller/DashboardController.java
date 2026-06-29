package com.lokesh.fms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lokesh.fms.dto.DashboardDto;
import com.lokesh.fms.service.DashboardService;

@RestController
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/api/dashboard")
    public DashboardDto getDashboard() {
        return dashboardService.getDashboard();
    }

}