package com.lokesh.fms.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lokesh.fms.dto.TripDto;
import com.lokesh.fms.entity.Customer;
import com.lokesh.fms.entity.Driver;
import com.lokesh.fms.entity.Trip;
import com.lokesh.fms.entity.Vehicle;
import com.lokesh.fms.repository.CustomerRepository;
import com.lokesh.fms.repository.DriverRepository;
import com.lokesh.fms.repository.TripRepository;
import com.lokesh.fms.repository.VehicleRepository;
import com.lokesh.fms.service.TripService;

@Service
public class TripServiceImpl implements TripService {

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public TripDto saveTrip(TripDto tripDto) {

        Driver driver = driverRepository.findById(tripDto.getDriverId()).orElse(null);
        Vehicle vehicle = vehicleRepository.findById(tripDto.getVehicleId()).orElse(null);
        Customer customer = customerRepository.findById(tripDto.getCustomerId()).orElse(null);

        Trip trip = new Trip();

        trip.setSource(tripDto.getSource());
        trip.setDestination(tripDto.getDestination());
        trip.setTripDate(tripDto.getTripDate());
        trip.setStartTime(tripDto.getStartTime());
        trip.setEndTime(tripDto.getEndTime());
        trip.setDistance(tripDto.getDistance());
        trip.setFare(tripDto.getFare());
        trip.setStatus(tripDto.getStatus());

        trip.setDriver(driver);
        trip.setVehicle(vehicle);
        trip.setCustomer(customer);

        Trip savedTrip = tripRepository.save(trip);

        TripDto response = new TripDto();

        response.setId(savedTrip.getId());
        response.setSource(savedTrip.getSource());
        response.setDestination(savedTrip.getDestination());
        response.setTripDate(savedTrip.getTripDate());
        response.setStartTime(savedTrip.getStartTime());
        response.setEndTime(savedTrip.getEndTime());
        response.setDistance(savedTrip.getDistance());
        response.setFare(savedTrip.getFare());
        response.setStatus(savedTrip.getStatus());

        response.setDriverId(savedTrip.getDriver().getId());
        response.setVehicleId(savedTrip.getVehicle().getId());
        response.setCustomerId(savedTrip.getCustomer().getId());

        return response;
    }

    @Override
    public List<TripDto> getAllTrips() {

        List<Trip> trips = tripRepository.findAll();
        List<TripDto> tripDtos = new ArrayList<>();

        for (Trip trip : trips) {

            TripDto dto = new TripDto();

            dto.setId(trip.getId());
            dto.setSource(trip.getSource());
            dto.setDestination(trip.getDestination());
            dto.setTripDate(trip.getTripDate());
            dto.setStartTime(trip.getStartTime());
            dto.setEndTime(trip.getEndTime());
            dto.setDistance(trip.getDistance());
            dto.setFare(trip.getFare());
            dto.setStatus(trip.getStatus());

            dto.setDriverId(trip.getDriver().getId());
            dto.setVehicleId(trip.getVehicle().getId());
            dto.setCustomerId(trip.getCustomer().getId());

            tripDtos.add(dto);
        }

        return tripDtos;
    }

    @Override
    public TripDto getTripById(Long id) {

        Trip trip = tripRepository.findById(id).orElse(null);

        if (trip == null) {
            return null;
        }

        TripDto dto = new TripDto();

        dto.setId(trip.getId());
        dto.setSource(trip.getSource());
        dto.setDestination(trip.getDestination());
        dto.setTripDate(trip.getTripDate());
        dto.setStartTime(trip.getStartTime());
        dto.setEndTime(trip.getEndTime());
        dto.setDistance(trip.getDistance());
        dto.setFare(trip.getFare());
        dto.setStatus(trip.getStatus());

        dto.setDriverId(trip.getDriver().getId());
        dto.setVehicleId(trip.getVehicle().getId());
        dto.setCustomerId(trip.getCustomer().getId());

        return dto;
    }

    @Override
    public TripDto updateTrip(Long id, TripDto tripDto) {

        Trip trip = tripRepository.findById(id).orElse(null);

        if (trip == null) {
            return null;
        }

        Driver driver = driverRepository.findById(tripDto.getDriverId()).orElse(null);
        Vehicle vehicle = vehicleRepository.findById(tripDto.getVehicleId()).orElse(null);
        Customer customer = customerRepository.findById(tripDto.getCustomerId()).orElse(null);

        trip.setSource(tripDto.getSource());
        trip.setDestination(tripDto.getDestination());
        trip.setTripDate(tripDto.getTripDate());
        trip.setStartTime(tripDto.getStartTime());
        trip.setEndTime(tripDto.getEndTime());
        trip.setDistance(tripDto.getDistance());
        trip.setFare(tripDto.getFare());
        trip.setStatus(tripDto.getStatus());

        trip.setDriver(driver);
        trip.setVehicle(vehicle);
        trip.setCustomer(customer);

        Trip updatedTrip = tripRepository.save(trip);

        TripDto response = new TripDto();

        response.setId(updatedTrip.getId());
        response.setSource(updatedTrip.getSource());
        response.setDestination(updatedTrip.getDestination());
        response.setTripDate(updatedTrip.getTripDate());
        response.setStartTime(updatedTrip.getStartTime());
        response.setEndTime(updatedTrip.getEndTime());
        response.setDistance(updatedTrip.getDistance());
        response.setFare(updatedTrip.getFare());
        response.setStatus(updatedTrip.getStatus());

        response.setDriverId(updatedTrip.getDriver().getId());
        response.setVehicleId(updatedTrip.getVehicle().getId());
        response.setCustomerId(updatedTrip.getCustomer().getId());

        return response;
    }

    @Override
    public void deleteTrip(Long id) {
        tripRepository.deleteById(id);
    }
}