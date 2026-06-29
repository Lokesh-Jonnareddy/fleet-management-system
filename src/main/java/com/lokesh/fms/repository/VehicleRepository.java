package com.lokesh.fms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lokesh.fms.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long>{

}
