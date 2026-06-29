package com.lokesh.fms.service;

import java.util.List;

import com.lokesh.fms.dto.VehicleDto;

public interface VehicleService {

    VehicleDto saveVehicle(VehicleDto vehicleDto);

    List<VehicleDto> getAllVehicles();

    VehicleDto getVehicleById(Long id);

    VehicleDto updateVehicle(Long id, VehicleDto vehicleDto);

    void deleteVehicle(Long id);

}