package com.lokesh.fms.service;

import java.util.List;

import com.lokesh.fms.dto.MaintenanceDto;

public interface MaintenanceService {

    MaintenanceDto saveMaintenance(MaintenanceDto maintenanceDto);

    List<MaintenanceDto> getAllMaintenances();

    MaintenanceDto getMaintenanceById(Long id);

    MaintenanceDto updateMaintenance(Long id, MaintenanceDto maintenanceDto);

    void deleteMaintenance(Long id);

}