package com.lokesh.fms.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "maintenance")
public class Maintenance {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private LocalDate serviceDate;

	@Column(nullable = false)
	private String serviceType;

	@Column(nullable = false)
	private Double serviceCost;

	@Column(nullable = false)
	private LocalDate nextServiceDate;

	@Column(nullable = false)
	private String remarks;

	@Column(nullable = false)
	private String status;

	@ManyToOne
	@JoinColumn(name = "vehicle_id")
	private Vehicle vehicle;

	public Maintenance() {
	}

	public Maintenance(Long id, LocalDate serviceDate, String serviceType, Double serviceCost,
			LocalDate nextServiceDate, String remarks, String status, Vehicle vehicle) {

		this.id = id;
		this.serviceDate = serviceDate;
		this.serviceType = serviceType;
		this.serviceCost = serviceCost;
		this.nextServiceDate = nextServiceDate;
		this.remarks = remarks;
		this.status = status;
		this.vehicle = vehicle;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getServiceDate() {
		return serviceDate;
	}

	public void setServiceDate(LocalDate serviceDate) {
		this.serviceDate = serviceDate;
	}

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public Double getServiceCost() {
		return serviceCost;
	}

	public void setServiceCost(Double serviceCost) {
		this.serviceCost = serviceCost;
	}

	public LocalDate getNextServiceDate() {
		return nextServiceDate;
	}

	public void setNextServiceDate(LocalDate nextServiceDate) {
		this.nextServiceDate = nextServiceDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	@Override
	public String toString() {
		return "Maintenance [id=" + id + ", serviceDate=" + serviceDate + ", serviceType=" + serviceType
				+ ", serviceCost=" + serviceCost + ", nextServiceDate=" + nextServiceDate + ", remarks=" + remarks
				+ ", status=" + status + "]";
	}
}