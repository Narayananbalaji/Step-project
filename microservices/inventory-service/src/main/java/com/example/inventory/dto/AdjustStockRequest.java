package com.example.inventory.dto;

public class AdjustStockRequest {
	private String sku;
	private String fromLocation; // optional for receiving
	private String toLocation;   // optional for dispatching
	private Integer deltaQuantity; // positive to add, negative to reduce

	public String getSku() { return sku; }
	public void setSku(String sku) { this.sku = sku; }
	public String getFromLocation() { return fromLocation; }
	public void setFromLocation(String fromLocation) { this.fromLocation = fromLocation; }
	public String getToLocation() { return toLocation; }
	public void setToLocation(String toLocation) { this.toLocation = toLocation; }
	public Integer getDeltaQuantity() { return deltaQuantity; }
	public void setDeltaQuantity(Integer deltaQuantity) { this.deltaQuantity = deltaQuantity; }
}