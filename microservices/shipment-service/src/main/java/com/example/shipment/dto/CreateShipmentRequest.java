package com.example.shipment.dto;

public class CreateShipmentRequest {
	private Long orderId;
	private String trackingNumber;
	private String currentLocation;

	public Long getOrderId() { return orderId; }
	public void setOrderId(Long orderId) { this.orderId = orderId; }
	public String getTrackingNumber() { return trackingNumber; }
	public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }
	public String getCurrentLocation() { return currentLocation; }
	public void setCurrentLocation(String currentLocation) { this.currentLocation = currentLocation; }
}