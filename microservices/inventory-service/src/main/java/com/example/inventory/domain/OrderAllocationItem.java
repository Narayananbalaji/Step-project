package com.example.inventory.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "order_allocation_items")
public class OrderAllocationItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "allocation_id")
	private OrderAllocation allocation;

	@Column(nullable = false)
	private String sku;

	@Column(nullable = false)
	private Integer quantity;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public OrderAllocation getAllocation() { return allocation; }
	public void setAllocation(OrderAllocation allocation) { this.allocation = allocation; }
	public String getSku() { return sku; }
	public void setSku(String sku) { this.sku = sku; }
	public Integer getQuantity() { return quantity; }
	public void setQuantity(Integer quantity) { this.quantity = quantity; }
}