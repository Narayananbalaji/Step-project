package com.example.inventory.repo;

import com.example.inventory.domain.OrderAllocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderAllocationRepository extends JpaRepository<OrderAllocation, Long> {
	Optional<OrderAllocation> findByOrderId(Long orderId);
}