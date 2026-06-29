package com.lokesh.fms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lokesh.fms.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}