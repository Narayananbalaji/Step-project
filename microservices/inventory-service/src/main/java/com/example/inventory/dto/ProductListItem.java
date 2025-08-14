package com.example.inventory.dto;

import java.math.BigDecimal;

public class ProductListItem {
	private String sku;
	private String name;
	private BigDecimal price;
	private Integer totalQuantity;

	public ProductListItem() {}
	public ProductListItem(String sku, String name, BigDecimal price, Integer totalQuantity) {
		this.sku = sku; this.name = name; this.price = price; this.totalQuantity = totalQuantity;
	}
	public String getSku() { return sku; }
	public void setSku(String sku) { this.sku = sku; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public BigDecimal getPrice() { return price; }
	public void setPrice(BigDecimal price) { this.price = price; }
	public Integer getTotalQuantity() { return totalQuantity; }
	public void setTotalQuantity(Integer totalQuantity) { this.totalQuantity = totalQuantity; }
}