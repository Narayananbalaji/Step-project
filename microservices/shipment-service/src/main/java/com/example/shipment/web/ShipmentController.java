package com.example.shipment.web;

import com.example.shipment.dto.CreateShipmentRequest;
import com.example.shipment.dto.ShipmentResponse;
import com.example.shipment.service.ShipmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {
	private final ShipmentService shipmentService;

	public ShipmentController(ShipmentService shipmentService) {
		this.shipmentService = shipmentService;
	}

	@PostMapping
	public ResponseEntity<ShipmentResponse> dispatch(@RequestBody CreateShipmentRequest req) {
		return ResponseEntity.ok(shipmentService.create(req));
	}

	@PostMapping("/{orderId}/out-for-delivery")
	public ResponseEntity<ShipmentResponse> ofd(@PathVariable Long orderId, @RequestParam String location) {
		return ResponseEntity.ok(shipmentService.markOutForDelivery(orderId, location));
	}

	@PostMapping("/{orderId}/delivered")
	public ResponseEntity<ShipmentResponse> delivered(@PathVariable Long orderId, @RequestParam String location) {
		return ResponseEntity.ok(shipmentService.markDelivered(orderId, location));
	}
}