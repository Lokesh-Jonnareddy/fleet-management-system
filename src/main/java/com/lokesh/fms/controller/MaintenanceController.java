package com.lokesh.fms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lokesh.fms.dto.MaintenanceDto;
import com.lokesh.fms.service.MaintenanceService;

@RestController
@RequestMapping("/api/maintenances")
public class MaintenanceController {

    @Autowired
    private MaintenanceService maintenanceService;

    @PostMapping
    public MaintenanceDto saveMaintenance(@RequestBody MaintenanceDto maintenanceDto) {
        return maintenanceService.saveMaintenance(maintenanceDto);
    }

    @GetMapping
    public List<MaintenanceDto> getAllMaintenances() {
        return maintenanceService.getAllMaintenances();
    }

    @GetMapping("/{id}")
    public MaintenanceDto getMaintenanceById(@PathVariable Long id) {
        return maintenanceService.getMaintenanceById(id);
    }

    @PutMapping("/{id}")
    public MaintenanceDto updateMaintenance(@PathVariable Long id,
                                            @RequestBody MaintenanceDto maintenanceDto) {
        return maintenanceService.updateMaintenance(id, maintenanceDto);
    }

    @DeleteMapping("/{id}")
    public String deleteMaintenance(@PathVariable Long id) {
        maintenanceService.deleteMaintenance(id);
        return "Maintenance deleted successfully.";
    }

}