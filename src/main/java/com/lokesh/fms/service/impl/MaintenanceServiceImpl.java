package com.lokesh.fms.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lokesh.fms.dto.MaintenanceDto;
import com.lokesh.fms.entity.Maintenance;
import com.lokesh.fms.entity.Vehicle;
import com.lokesh.fms.repository.MaintenanceRepository;
import com.lokesh.fms.repository.VehicleRepository;
import com.lokesh.fms.service.MaintenanceService;

@Service
public class MaintenanceServiceImpl implements MaintenanceService {

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public MaintenanceDto saveMaintenance(MaintenanceDto maintenanceDto) {

        Vehicle vehicle = vehicleRepository.findById(maintenanceDto.getVehicleId()).orElse(null);

        Maintenance maintenance = new Maintenance();

        maintenance.setServiceDate(maintenanceDto.getServiceDate());
        maintenance.setServiceType(maintenanceDto.getServiceType());
        maintenance.setServiceCost(maintenanceDto.getServiceCost());
        maintenance.setNextServiceDate(maintenanceDto.getNextServiceDate());
        maintenance.setRemarks(maintenanceDto.getRemarks());
        maintenance.setStatus(maintenanceDto.getStatus());
        maintenance.setVehicle(vehicle);

        Maintenance savedMaintenance = maintenanceRepository.save(maintenance);

        MaintenanceDto response = new MaintenanceDto();

        response.setId(savedMaintenance.getId());
        response.setServiceDate(savedMaintenance.getServiceDate());
        response.setServiceType(savedMaintenance.getServiceType());
        response.setServiceCost(savedMaintenance.getServiceCost());
        response.setNextServiceDate(savedMaintenance.getNextServiceDate());
        response.setRemarks(savedMaintenance.getRemarks());
        response.setStatus(savedMaintenance.getStatus());
        response.setVehicleId(savedMaintenance.getVehicle().getId());

        return response;
    }

    @Override
    public List<MaintenanceDto> getAllMaintenances() {

        List<Maintenance> maintenances = maintenanceRepository.findAll();
        List<MaintenanceDto> maintenanceDtos = new ArrayList<>();

        for (Maintenance maintenance : maintenances) {

            MaintenanceDto dto = new MaintenanceDto();

            dto.setId(maintenance.getId());
            dto.setServiceDate(maintenance.getServiceDate());
            dto.setServiceType(maintenance.getServiceType());
            dto.setServiceCost(maintenance.getServiceCost());
            dto.setNextServiceDate(maintenance.getNextServiceDate());
            dto.setRemarks(maintenance.getRemarks());
            dto.setStatus(maintenance.getStatus());
            dto.setVehicleId(maintenance.getVehicle().getId());

            maintenanceDtos.add(dto);
        }

        return maintenanceDtos;
    }

    @Override
    public MaintenanceDto getMaintenanceById(Long id) {

        Maintenance maintenance = maintenanceRepository.findById(id).orElse(null);

        if (maintenance == null) {
            return null;
        }

        MaintenanceDto dto = new MaintenanceDto();

        dto.setId(maintenance.getId());
        dto.setServiceDate(maintenance.getServiceDate());
        dto.setServiceType(maintenance.getServiceType());
        dto.setServiceCost(maintenance.getServiceCost());
        dto.setNextServiceDate(maintenance.getNextServiceDate());
        dto.setRemarks(maintenance.getRemarks());
        dto.setStatus(maintenance.getStatus());
        dto.setVehicleId(maintenance.getVehicle().getId());

        return dto;
    }

    @Override
    public MaintenanceDto updateMaintenance(Long id, MaintenanceDto maintenanceDto) {

        Maintenance maintenance = maintenanceRepository.findById(id).orElse(null);

        if (maintenance == null) {
            return null;
        }

        Vehicle vehicle = vehicleRepository.findById(maintenanceDto.getVehicleId()).orElse(null);

        maintenance.setServiceDate(maintenanceDto.getServiceDate());
        maintenance.setServiceType(maintenanceDto.getServiceType());
        maintenance.setServiceCost(maintenanceDto.getServiceCost());
        maintenance.setNextServiceDate(maintenanceDto.getNextServiceDate());
        maintenance.setRemarks(maintenanceDto.getRemarks());
        maintenance.setStatus(maintenanceDto.getStatus());
        maintenance.setVehicle(vehicle);

        Maintenance updatedMaintenance = maintenanceRepository.save(maintenance);

        MaintenanceDto response = new MaintenanceDto();

        response.setId(updatedMaintenance.getId());
        response.setServiceDate(updatedMaintenance.getServiceDate());
        response.setServiceType(updatedMaintenance.getServiceType());
        response.setServiceCost(updatedMaintenance.getServiceCost());
        response.setNextServiceDate(updatedMaintenance.getNextServiceDate());
        response.setRemarks(updatedMaintenance.getRemarks());
        response.setStatus(updatedMaintenance.getStatus());
        response.setVehicleId(updatedMaintenance.getVehicle().getId());

        return response;
    }

    @Override
    public void deleteMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }

}