package com.lokesh.fms.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lokesh.fms.dto.DriverDto;
import com.lokesh.fms.entity.Driver;
import com.lokesh.fms.repository.DriverRepository;
import com.lokesh.fms.service.DriverService;

@Service
public class DriverServiceImpl implements DriverService {

    @Autowired
    private DriverRepository driverRepository;

    @Override
    public DriverDto saveDriver(DriverDto driverDto) {

        Driver driver = new Driver();

        driver.setFirstName(driverDto.getFirstName());
        driver.setLastName(driverDto.getLastName());
        driver.setEmail(driverDto.getEmail());
        driver.setPhoneNumber(driverDto.getPhoneNumber());
        driver.setLicenseNumber(driverDto.getLicenseNumber());
        driver.setLicenseExpiry(driverDto.getLicenseExpiry());
        driver.setAddress(driverDto.getAddress());
        driver.setStatus(driverDto.getStatus());

        Driver savedDriver = driverRepository.save(driver);

        DriverDto response = new DriverDto();

        response.setId(savedDriver.getId());
        response.setFirstName(savedDriver.getFirstName());
        response.setLastName(savedDriver.getLastName());
        response.setEmail(savedDriver.getEmail());
        response.setPhoneNumber(savedDriver.getPhoneNumber());
        response.setLicenseNumber(savedDriver.getLicenseNumber());
        response.setLicenseExpiry(savedDriver.getLicenseExpiry());
        response.setAddress(savedDriver.getAddress());
        response.setStatus(savedDriver.getStatus());

        return response;
    }

    @Override
    public List<DriverDto> getAllDrivers() {

        List<Driver> drivers = driverRepository.findAll();
        List<DriverDto> driverDtos = new ArrayList<>();

        for (Driver driver : drivers) {

            DriverDto dto = new DriverDto();

            dto.setId(driver.getId());
            dto.setFirstName(driver.getFirstName());
            dto.setLastName(driver.getLastName());
            dto.setEmail(driver.getEmail());
            dto.setPhoneNumber(driver.getPhoneNumber());
            dto.setLicenseNumber(driver.getLicenseNumber());
            dto.setLicenseExpiry(driver.getLicenseExpiry());
            dto.setAddress(driver.getAddress());
            dto.setStatus(driver.getStatus());

            driverDtos.add(dto);
        }

        return driverDtos;
    }

    @Override
    public DriverDto getDriverById(Long id) {

        Driver driver = driverRepository.findById(id).orElse(null);

        if (driver == null) {
            return null;
        }

        DriverDto dto = new DriverDto();

        dto.setId(driver.getId());
        dto.setFirstName(driver.getFirstName());
        dto.setLastName(driver.getLastName());
        dto.setEmail(driver.getEmail());
        dto.setPhoneNumber(driver.getPhoneNumber());
        dto.setLicenseNumber(driver.getLicenseNumber());
        dto.setLicenseExpiry(driver.getLicenseExpiry());
        dto.setAddress(driver.getAddress());
        dto.setStatus(driver.getStatus());

        return dto;
    }

    @Override
    public DriverDto updateDriver(Long id, DriverDto driverDto) {

        Driver driver = driverRepository.findById(id).orElse(null);

        if (driver == null) {
            return null;
        }

        driver.setFirstName(driverDto.getFirstName());
        driver.setLastName(driverDto.getLastName());
        driver.setEmail(driverDto.getEmail());
        driver.setPhoneNumber(driverDto.getPhoneNumber());
        driver.setLicenseNumber(driverDto.getLicenseNumber());
        driver.setLicenseExpiry(driverDto.getLicenseExpiry());
        driver.setAddress(driverDto.getAddress());
        driver.setStatus(driverDto.getStatus());

        Driver updatedDriver = driverRepository.save(driver);

        DriverDto response = new DriverDto();

        response.setId(updatedDriver.getId());
        response.setFirstName(updatedDriver.getFirstName());
        response.setLastName(updatedDriver.getLastName());
        response.setEmail(updatedDriver.getEmail());
        response.setPhoneNumber(updatedDriver.getPhoneNumber());
        response.setLicenseNumber(updatedDriver.getLicenseNumber());
        response.setLicenseExpiry(updatedDriver.getLicenseExpiry());
        response.setAddress(updatedDriver.getAddress());
        response.setStatus(updatedDriver.getStatus());

        return response;
    }

    @Override
    public void deleteDriver(Long id) {
        driverRepository.deleteById(id);
    }
    
    
}