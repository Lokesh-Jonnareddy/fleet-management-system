package com.lokesh.fms.dto;

import java.time.LocalDate;

public class MaintenanceDto {

    private Long id;

    private LocalDate serviceDate;

    private String serviceType;

    private Double serviceCost;

    private LocalDate nextServiceDate;

    private String remarks;

    private String status;

    private Long vehicleId;

    public MaintenanceDto() {
    }

    public MaintenanceDto(Long id, LocalDate serviceDate,
            String serviceType, Double serviceCost,
            LocalDate nextServiceDate, String remarks,
            String status, Long vehicleId) {

        this.id = id;
        this.serviceDate = serviceDate;
        this.serviceType = serviceType;
        this.serviceCost = serviceCost;
        this.nextServiceDate = nextServiceDate;
        this.remarks = remarks;
        this.status = status;
        this.vehicleId = vehicleId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public Double getServiceCost() {
        return serviceCost;
    }

    public void setServiceCost(Double serviceCost) {
        this.serviceCost = serviceCost;
    }

    public LocalDate getNextServiceDate() {
        return nextServiceDate;
    }

    public void setNextServiceDate(LocalDate nextServiceDate) {
        this.nextServiceDate = nextServiceDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

}