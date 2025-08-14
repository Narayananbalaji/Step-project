package com.example.shipment.repo;

import com.example.shipment.domain.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
	Optional<Shipment> findByOrderId(Long orderId);
}