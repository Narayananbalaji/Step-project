package com.example.inventory.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "location_stock", uniqueConstraints = {
		@UniqueConstraint(name = "uk_product_location", columnNames = {"product_id", "location_code"})
})
public class LocationStock {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "product_id")
	private Product product;

	@Column(name = "location_code", nullable = false)
	private String locationCode;

	@Column(nullable = false)
	private Integer quantity = 0;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
}