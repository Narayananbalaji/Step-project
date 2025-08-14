package com.example.shipment.web;

import com.example.shipment.domain.Shipment;
import com.example.shipment.repo.ShipmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentQueryController {
	private final ShipmentRepository shipmentRepository;

	public ShipmentQueryController(ShipmentRepository shipmentRepository) {
		this.shipmentRepository = shipmentRepository;
	}

	@GetMapping("/by-order/{orderId}")
	public ResponseEntity<Shipment> byOrder(@PathVariable Long orderId) {
		return shipmentRepository.findByOrderId(orderId)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
}