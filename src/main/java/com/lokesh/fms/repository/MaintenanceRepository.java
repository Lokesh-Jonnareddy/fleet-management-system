package com.lokesh.fms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lokesh.fms.entity.Maintenance;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long>{

}
