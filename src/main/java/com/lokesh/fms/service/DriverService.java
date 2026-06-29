package com.lokesh.fms.service;

import java.util.List;

import com.lokesh.fms.dto.DriverDto;

public interface DriverService {

    DriverDto saveDriver(DriverDto driverDto);

    List<DriverDto> getAllDrivers();

    DriverDto getDriverById(Long id);

    DriverDto updateDriver(Long id, DriverDto driverDto);

    void deleteDriver(Long id);

}