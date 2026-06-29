package com.lokesh.fms.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class TripDto {

    private Long id;

    private String source;

    private String destination;

    private LocalDate tripDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private Double distance;

    private Double fare;

    private String status;

    private Long driverId;

    private Long vehicleId;

    private Long customerId;

    public TripDto() {
    }

    public TripDto(Long id, String source, String destination,
            LocalDate tripDate, LocalTime startTime,
            LocalTime endTime, Double distance,
            Double fare, String status,
            Long driverId, Long vehicleId, Long customerId) {

        this.id = id;
        this.source = source;
        this.destination = destination;
        this.tripDate = tripDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.distance = distance;
        this.fare = fare;
        this.status = status;
        this.driverId = driverId;
        this.vehicleId = vehicleId;
        this.customerId = customerId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getTripDate() {
        return tripDate;
    }

    public void setTripDate(LocalDate tripDate) {
        this.tripDate = tripDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public Double getDistance() {
        return distance;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }

    public Double getFare() {
        return fare;
    }

    public void setFare(Double fare) {
        this.fare = fare;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getDriverId() {
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}