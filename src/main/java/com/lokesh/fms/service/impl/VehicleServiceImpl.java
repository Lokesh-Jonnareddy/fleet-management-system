package com.lokesh.fms.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lokesh.fms.dto.VehicleDto;
import com.lokesh.fms.entity.Vehicle;
import com.lokesh.fms.repository.VehicleRepository;
import com.lokesh.fms.service.VehicleService;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public VehicleDto saveVehicle(VehicleDto vehicleDto) {

        Vehicle vehicle = new Vehicle();

        vehicle.setVehicleNumber(vehicleDto.getVehicleNumber());
        vehicle.setVehicleType(vehicleDto.getVehicleType());
        vehicle.setBrand(vehicleDto.getBrand());
        vehicle.setModel(vehicleDto.getModel());
        vehicle.setManufactureYear(vehicleDto.getManufactureYear());
        vehicle.setFuelType(vehicleDto.getFuelType());
        vehicle.setSeatingCapacity(vehicleDto.getSeatingCapacity());
        vehicle.setStatus(vehicleDto.getStatus());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        VehicleDto response = new VehicleDto();

        response.setId(savedVehicle.getId());
        response.setVehicleNumber(savedVehicle.getVehicleNumber());
        response.setVehicleType(savedVehicle.getVehicleType());
        response.setBrand(savedVehicle.getBrand());
        response.setModel(savedVehicle.getModel());
        response.setManufactureYear(savedVehicle.getManufactureYear());
        response.setFuelType(savedVehicle.getFuelType());
        response.setSeatingCapacity(savedVehicle.getSeatingCapacity());
        response.setStatus(savedVehicle.getStatus());

        return response;
    }

    @Override
    public List<VehicleDto> getAllVehicles() {

        List<Vehicle> vehicles = vehicleRepository.findAll();
        List<VehicleDto> vehicleDtos = new ArrayList<>();

        for (Vehicle vehicle : vehicles) {

            VehicleDto dto = new VehicleDto();

            dto.setId(vehicle.getId());
            dto.setVehicleNumber(vehicle.getVehicleNumber());
            dto.setVehicleType(vehicle.getVehicleType());
            dto.setBrand(vehicle.getBrand());
            dto.setModel(vehicle.getModel());
            dto.setManufactureYear(vehicle.getManufactureYear());
            dto.setFuelType(vehicle.getFuelType());
            dto.setSeatingCapacity(vehicle.getSeatingCapacity());
            dto.setStatus(vehicle.getStatus());

            vehicleDtos.add(dto);
        }

        return vehicleDtos;
    }

    @Override
    public VehicleDto getVehicleById(Long id) {

        Vehicle vehicle = vehicleRepository.findById(id).orElse(null);

        if (vehicle == null) {
            return null;
        }

        VehicleDto dto = new VehicleDto();

        dto.setId(vehicle.getId());
        dto.setVehicleNumber(vehicle.getVehicleNumber());
        dto.setVehicleType(vehicle.getVehicleType());
        dto.setBrand(vehicle.getBrand());
        dto.setModel(vehicle.getModel());
        dto.setManufactureYear(vehicle.getManufactureYear());
        dto.setFuelType(vehicle.getFuelType());
        dto.setSeatingCapacity(vehicle.getSeatingCapacity());
        dto.setStatus(vehicle.getStatus());

        return dto;
    }

    @Override
    public VehicleDto updateVehicle(Long id, VehicleDto vehicleDto) {

        Vehicle vehicle = vehicleRepository.findById(id).orElse(null);

        if (vehicle == null) {
            return null;
        }

        vehicle.setVehicleNumber(vehicleDto.getVehicleNumber());
        vehicle.setVehicleType(vehicleDto.getVehicleType());
        vehicle.setBrand(vehicleDto.getBrand());
        vehicle.setModel(vehicleDto.getModel());
        vehicle.setManufactureYear(vehicleDto.getManufactureYear());
        vehicle.setFuelType(vehicleDto.getFuelType());
        vehicle.setSeatingCapacity(vehicleDto.getSeatingCapacity());
        vehicle.setStatus(vehicleDto.getStatus());

        Vehicle updatedVehicle = vehicleRepository.save(vehicle);

        VehicleDto response = new VehicleDto();

        response.setId(updatedVehicle.getId());
        response.setVehicleNumber(updatedVehicle.getVehicleNumber());
        response.setVehicleType(updatedVehicle.getVehicleType());
        response.setBrand(updatedVehicle.getBrand());
        response.setModel(updatedVehicle.getModel());
        response.setManufactureYear(updatedVehicle.getManufactureYear());
        response.setFuelType(updatedVehicle.getFuelType());
        response.setSeatingCapacity(updatedVehicle.getSeatingCapacity());
        response.setStatus(updatedVehicle.getStatus());

        return response;
    }

    @Override
    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
    }

}