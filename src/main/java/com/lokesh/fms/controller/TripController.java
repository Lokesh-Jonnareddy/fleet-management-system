package com.lokesh.fms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lokesh.fms.dto.TripDto;
import com.lokesh.fms.service.TripService;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    @Autowired
    private TripService tripService;

    @PostMapping
    public TripDto saveTrip(@RequestBody TripDto tripDto) {
        return tripService.saveTrip(tripDto);
    }

    @GetMapping
    public List<TripDto> getAllTrips() {
        return tripService.getAllTrips();
    }

    @GetMapping("/{id}")
    public TripDto getTripById(@PathVariable Long id) {
        return tripService.getTripById(id);
    }

    @PutMapping("/{id}")
    public TripDto updateTrip(@PathVariable Long id,
                              @RequestBody TripDto tripDto) {
        return tripService.updateTrip(id, tripDto);
    }

    @DeleteMapping("/{id}")
    public String deleteTrip(@PathVariable Long id) {
        tripService.deleteTrip(id);
        return "Trip deleted successfully.";
    }
}