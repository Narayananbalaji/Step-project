package com.example.shipment.service;

import com.example.shipment.domain.Shipment;
import com.example.shipment.dto.CreateShipmentRequest;
import com.example.shipment.dto.ShipmentResponse;
import com.example.shipment.repo.ShipmentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class ShipmentService {
	private final ShipmentRepository shipmentRepository;
	private final KafkaTemplate<String, Object> kafkaTemplate;
	private final String shipmentTopic;
	private final String inventoryTopic;

	public ShipmentService(ShipmentRepository shipmentRepository, KafkaTemplate<String, Object> kafkaTemplate,
						 @Value("${app.kafka.topics.shipment}") String shipmentTopic,
						 @Value("${app.kafka.topics.inventory}") String inventoryTopic) {
		this.shipmentRepository = shipmentRepository;
		this.kafkaTemplate = kafkaTemplate;
		this.shipmentTopic = shipmentTopic;
		this.inventoryTopic = inventoryTopic;
	}

	@Transactional
	public ShipmentResponse create(CreateShipmentRequest req) {
		Shipment shipment = new Shipment();
		shipment.setOrderId(req.getOrderId());
		shipment.setTrackingNumber(req.getTrackingNumber());
		shipment.setCurrentLocation(req.getCurrentLocation());
		shipment.setStatus("DISPATCHED");
		Shipment saved = shipmentRepository.save(shipment);

		Map<String, Object> event = new HashMap<>();
		event.put("event", "SHIPMENT_DISPATCHED");
		event.put("orderId", saved.getOrderId());
		event.put("shipmentId", saved.getId());
		event.put("trackingNumber", saved.getTrackingNumber());
		kafkaTemplate.send(shipmentTopic, event);

		// Publish inventory deduction example (from warehouse to in-transit)
		Map<String, Object> inv = new HashMap<>();
		inv.put("event", "INVENTORY_STOCK_ADJUST_REQUEST");
		inv.put("reason", "DISPATCH");
		inv.put("orderId", saved.getOrderId());
		kafkaTemplate.send(inventoryTopic, inv);

		return toResponse(saved);
	}

	@Transactional
	public ShipmentResponse markOutForDelivery(Long orderId, String location) {
		Shipment shipment = shipmentRepository.findByOrderId(orderId).orElseThrow();
		shipment.setStatus("OUT_FOR_DELIVERY");
		shipment.setCurrentLocation(location);
		Shipment saved = shipmentRepository.save(shipment);

		Map<String, Object> event = new HashMap<>();
		event.put("event", "SHIPMENT_OUT_FOR_DELIVERY");
		event.put("orderId", saved.getOrderId());
		event.put("shipmentId", saved.getId());
		event.put("location", saved.getCurrentLocation());
		kafkaTemplate.send(shipmentTopic, event);
		return toResponse(saved);
	}

	@Transactional
	public ShipmentResponse markDelivered(Long orderId, String location) {
		Shipment shipment = shipmentRepository.findByOrderId(orderId).orElseThrow();
		shipment.setStatus("DELIVERED");
		shipment.setCurrentLocation(location);
		Shipment saved = shipmentRepository.save(shipment);

		Map<String, Object> event = new HashMap<>();
		event.put("event", "SHIPMENT_DELIVERED");
		event.put("orderId", saved.getOrderId());
		event.put("shipmentId", saved.getId());
		kafkaTemplate.send(shipmentTopic, event);
		return toResponse(saved);
	}

	private ShipmentResponse toResponse(Shipment s) {
		ShipmentResponse resp = new ShipmentResponse();
		resp.setShipmentId(s.getId());
		resp.setOrderId(s.getOrderId());
		resp.setStatus(s.getStatus());
		resp.setTrackingNumber(s.getTrackingNumber());
		resp.setCurrentLocation(s.getCurrentLocation());
		return resp;
	}
}