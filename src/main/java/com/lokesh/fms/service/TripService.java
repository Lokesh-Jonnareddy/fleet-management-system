package com.lokesh.fms.service;

import java.util.List;

import com.lokesh.fms.dto.TripDto;

public interface TripService {

    TripDto saveTrip(TripDto tripDto);

    List<TripDto> getAllTrips();

    TripDto getTripById(Long id);

    TripDto updateTrip(Long id, TripDto tripDto);

    void deleteTrip(Long id);

}