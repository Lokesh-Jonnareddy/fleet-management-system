package com.lokesh.fms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lokesh.fms.dto.DriverDto;
import com.lokesh.fms.service.DriverService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    @Autowired
    private DriverService driverService;

    @PostMapping
    public DriverDto saveDriver(@Valid @RequestBody DriverDto driverDto) {
        return driverService.saveDriver(driverDto);
    }

    @GetMapping
    public List<DriverDto> getAllDrivers() {
        return driverService.getAllDrivers();
    }

    @GetMapping("/{id}")
    public DriverDto getDriverById(@PathVariable Long id) {
        return driverService.getDriverById(id);
    }

    @PutMapping("/{id}")
    public DriverDto updateDriver(@Valid @PathVariable Long id, @RequestBody DriverDto driverDto) {
        return driverService.updateDriver(id, driverDto);
    }

    @DeleteMapping("/{id}")
    public String deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
        return "Driver deleted successfully.";
    }
}