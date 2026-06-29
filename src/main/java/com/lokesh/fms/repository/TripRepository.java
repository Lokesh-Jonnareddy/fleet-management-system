package com.lokesh.fms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lokesh.fms.entity.Trip;

public interface TripRepository extends JpaRepository<Trip, Long> {

}