package com.example.inventory.domain;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "order_allocations", uniqueConstraints = @UniqueConstraint(name = "uk_order_id", columnNames = "order_id"))
public class OrderAllocation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "order_id", nullable = false)
	private Long orderId;

	@Column(nullable = false)
	private String status; // ALLOCATED, DISPATCHED, OFD, DELIVERED

	@OneToMany(mappedBy = "allocation", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<OrderAllocationItem> items = new ArrayList<>();

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Long getOrderId() { return orderId; }
	public void setOrderId(Long orderId) { this.orderId = orderId; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public List<OrderAllocationItem> getItems() { return items; }
	public void setItems(List<OrderAllocationItem> items) { this.items = items; }
}