package com.example.shipment.dto;

public class ShipmentResponse {
	private Long shipmentId;
	private Long orderId;
	private String status;
	private String trackingNumber;
	private String currentLocation;

	public Long getShipmentId() { return shipmentId; }
	public void setShipmentId(Long shipmentId) { this.shipmentId = shipmentId; }
	public Long getOrderId() { return orderId; }
	public void setOrderId(Long orderId) { this.orderId = orderId; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getTrackingNumber() { return trackingNumber; }
	public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }
	public String getCurrentLocation() { return currentLocation; }
	public void setCurrentLocation(String currentLocation) { this.currentLocation = currentLocation; }
}