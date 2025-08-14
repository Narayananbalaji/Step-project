package com.example.order.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String customerId;

	@Column(nullable = false)
	private String status; // CREATED, PAID, DISPATCHED, OUT_FOR_DELIVERY, DELIVERED, CANCELLED, RETURN_REQUESTED, REPLACEMENT_REQUESTED

	@Column(precision = 12, scale = 2)
	private BigDecimal totalAmount;

	private LocalDate deliveryDate;
	private LocalTime timeSlotStart;
	private LocalTime timeSlotEnd;

	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<OrderItem> items = new ArrayList<>();

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getCustomerId() { return customerId; }
	public void setCustomerId(String customerId) { this.customerId = customerId; }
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
	public List<OrderItem> getItems() { return items; }
	public void setItems(List<OrderItem> items) { this.items = items; }
}