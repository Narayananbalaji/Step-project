package com.example.order.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
public class OrderItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "order_id")
	private Order order;

	@Column(nullable = false)
	private String sku;

	@Column(nullable = false)
	private Integer quantity;

	@Column(precision = 12, scale = 2)
	private BigDecimal price;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Order getOrder() { return order; }
	public void setOrder(Order order) { this.order = order; }
	public String getSku() { return sku; }
	public void setSku(String sku) { this.sku = sku; }
	public Integer getQuantity() { return quantity; }
	public void setQuantity(Integer quantity) { this.quantity = quantity; }
	public BigDecimal getPrice() { return price; }
	public void setPrice(BigDecimal price) { this.price = price; }
}