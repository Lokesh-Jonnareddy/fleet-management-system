package com.lokesh.fms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lokesh.fms.dto.DashboardDto;
import com.lokesh.fms.repository.CustomerRepository;
import com.lokesh.fms.repository.DriverRepository;
import com.lokesh.fms.repository.MaintenanceRepository;
import com.lokesh.fms.repository.TripRepository;
import com.lokesh.fms.repository.VehicleRepository;
import com.lokesh.fms.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @Override
    public DashboardDto getDashboard() {

        return new DashboardDto(
                driverRepository.count(),
                vehicleRepository.count(),
                customerRepository.count(),
                tripRepository.count(),
                maintenanceRepository.count());

    }

}