package com.example.inventory.dto;

import java.math.BigDecimal;

public class UploadStockRequest {
	private String sku;
	private String name;
	private String description;
	private BigDecimal price;
	private String locationCode;
	private Integer quantity;

	public String getSku() { return sku; }
	public void setSku(String sku) { this.sku = sku; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	public BigDecimal getPrice() { return price; }
	public void setPrice(BigDecimal price) { this.price = price; }
	public String getLocationCode() { return locationCode; }
	public void setLocationCode(String locationCode) { this.locationCode = locationCode; }
	public Integer getQuantity() { return quantity; }
	public void setQuantity(Integer quantity) { this.quantity = quantity; }
}