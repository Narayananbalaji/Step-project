package com.example.order.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class OrderResponse {
	private Long orderId;
	private String status;
	private BigDecimal totalAmount;
	private LocalDate deliveryDate;
	private LocalTime timeSlotStart;
	private LocalTime timeSlotEnd;
	private List<Item> items;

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

	public Long getOrderId() { return orderId; }
	public void setOrderId(Long orderId) { this.orderId = orderId; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public BigDecimal getTotalAmount() { return totalAmount; }
	public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
	public LocalDate getDeliveryDate() { return deliveryDate; }
	public void setDeliveryDate(LocalDate deliveryDate) { this.deliveryDate = deliveryDate; }
	public LocalTime getTimeSlotStart() { return timeSlotStart; }
	public void setTimeSlotStart(LocalTime timeSlotStart) { this.timeSlotStart = timeSlotStart; }
	public LocalTime getTimeSlotEnd() { return timeSlotEnd; }
	public void setTimeSlotEnd(LocalTime timeSlotEnd) { this.timeSlotEnd = timeSlotEnd; }
	public List<Item> getItems() { return items; }
	public void setItems(List<Item> items) { this.items = items; }
}