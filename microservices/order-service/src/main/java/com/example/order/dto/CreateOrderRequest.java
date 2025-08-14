package com.example.order.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class CreateOrderRequest {
	private String customerId;
	private List<Item> items;
	private LocalDate deliveryDate;
	private LocalTime timeSlotStart;
	private LocalTime timeSlotEnd;

	public static class Item {
		private String sku;
		private Integer quantity;
		private BigDecimal price;
		public String getSku() { return sku; }
		public void setSku(String sku) { this.sku = sku; }
		public Integer getQuantity() { return quantity; }
		public void setQuantity(Integer quantity) { this.quantity = quantity; }
		public BigDecimal getPrice() { return price; }
		public void setPrice(BigDecimal price) { this.price = price; }
	}

	public String getCustomerId() { return customerId; }
	public void setCustomerId(String customerId) { this.customerId = customerId; }
	public List<Item> getItems() { return items; }
	public void setItems(List<Item> items) { this.items = items; }
	public LocalDate getDeliveryDate() { return deliveryDate; }
	public void setDeliveryDate(LocalDate deliveryDate) { this.deliveryDate = deliveryDate; }
	public LocalTime getTimeSlotStart() { return timeSlotStart; }
	public void setTimeSlotStart(LocalTime timeSlotStart) { this.timeSlotStart = timeSlotStart; }
	public LocalTime getTimeSlotEnd() { return timeSlotEnd; }
	public void setTimeSlotEnd(LocalTime timeSlotEnd) { this.timeSlotEnd = timeSlotEnd; }
}