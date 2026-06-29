package com.lokesh.fms.dto;

public class DashboardDto {

    private long totalDrivers;
    private long totalVehicles;
    private long totalCustomers;
    private long totalTrips;
    private long totalMaintenance;

    public DashboardDto() {
    }

    public DashboardDto(long totalDrivers, long totalVehicles,
            long totalCustomers, long totalTrips,
            long totalMaintenance) {

        this.totalDrivers = totalDrivers;
        this.totalVehicles = totalVehicles;
        this.totalCustomers = totalCustomers;
        this.totalTrips = totalTrips;
        this.totalMaintenance = totalMaintenance;
    }

    public long getTotalDrivers() {
        return totalDrivers;
    }

    public void setTotalDrivers(long totalDrivers) {
        this.totalDrivers = totalDrivers;
    }

    public long getTotalVehicles() {
        return totalVehicles;
    }

    public void setTotalVehicles(long totalVehicles) {
        this.totalVehicles = totalVehicles;
    }

    public long getTotalCustomers() {
        return totalCustomers;
    }

    public void setTotalCustomers(long totalCustomers) {
        this.totalCustomers = totalCustomers;
    }

    public long getTotalTrips() {
        return totalTrips;
    }

    public void setTotalTrips(long totalTrips) {
        this.totalTrips = totalTrips;
    }

    public long getTotalMaintenance() {
        return totalMaintenance;
    }

    public void setTotalMaintenance(long totalMaintenance) {
        this.totalMaintenance = totalMaintenance;
    }

}