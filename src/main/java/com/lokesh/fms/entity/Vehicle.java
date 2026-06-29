package com.lokesh.fms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehicles")
public class Vehicle {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "vehicle_number", nullable = false, unique = true)
	private String vehicleNumber;

	@Column(name = "vehicle_type", nullable = false)
	private String vehicleType;

	@Column(nullable = false)
	private String brand;

	@Column(nullable = false)
	private String model;

	@Column(name = "manufacture_year", nullable = false)
	private Integer manufactureYear;

	@Column(name = "fuel_type", nullable = false)
	private String fuelType;

	@Column(name = "seating_capacity", nullable = false)
	private Integer seatingCapacity;

	@Column(nullable = false)
	private String status;

	public Vehicle() {
	}

	public Vehicle(Long id, String vehicleNumber, String vehicleType, String brand, String model,
			Integer manufactureYear, String fuelType, Integer seatingCapacity, String status) {
		this.id = id;
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
		this.brand = brand;
		this.model = model;
		this.manufactureYear = manufactureYear;
		this.fuelType = fuelType;
		this.seatingCapacity = seatingCapacity;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public Integer getManufactureYear() {
		return manufactureYear;
	}

	public void setManufactureYear(Integer manufactureYear) {
		this.manufactureYear = manufactureYear;
	}

	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}

	public Integer getSeatingCapacity() {
		return seatingCapacity;
	}

	public void setSeatingCapacity(Integer seatingCapacity) {
		this.seatingCapacity = seatingCapacity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Vehicle [id=" + id + ", vehicleNumber=" + vehicleNumber + ", vehicleType=" + vehicleType + ", brand="
				+ brand + ", model=" + model + ", manufactureYear=" + manufactureYear + ", fuelType=" + fuelType
				+ ", seatingCapacity=" + seatingCapacity + ", status=" + status + "]";
	}

}
