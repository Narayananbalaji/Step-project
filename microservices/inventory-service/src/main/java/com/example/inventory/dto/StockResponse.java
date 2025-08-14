package com.example.inventory.dto;

import java.math.BigDecimal;

public class StockResponse {
	private String sku;
	private String name;
	private BigDecimal price;
	private String locationCode;
	private Integer quantity;

	public StockResponse() {}

	public StockResponse(String sku, String name, BigDecimal price, String locationCode, Integer quantity) {
		this.sku = sku;
		this.name = name;
		this.price = price;
		this.locationCode = locationCode;
		this.quantity = quantity;
	}

	public String getSku() { return sku; }
	public void setSku(String sku) { this.sku = sku; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public BigDecimal getPrice() { return price; }
	public void setPrice(BigDecimal price) { this.price = price; }
	public String getLocationCode() { return locationCode; }
	public void setLocationCode(String locationCode) { this.locationCode = locationCode; }
	public Integer getQuantity() { return quantity; }
	public void setQuantity(Integer quantity) { this.quantity = quantity; }
}