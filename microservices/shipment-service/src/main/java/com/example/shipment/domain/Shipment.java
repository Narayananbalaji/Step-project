package com.example.shipment.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "shipments")
public class Shipment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private Long orderId;

	@Column(nullable = false)
	private String status; // CREATED, DISPATCHED, OUT_FOR_DELIVERY, DELIVERED

	@Column
	private String trackingNumber;

	@Column
	private String currentLocation;

	@Column(nullable = false)
	private Instant createdAt = Instant.now();

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Long getOrderId() { return orderId; }
	public void setOrderId(Long orderId) { this.orderId = orderId; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getTrackingNumber() { return trackingNumber; }
	public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }
	public String getCurrentLocation() { return currentLocation; }
	public void setCurrentLocation(String currentLocation) { this.currentLocation = currentLocation; }
	public Instant getCreatedAt() { return createdAt; }
	public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}