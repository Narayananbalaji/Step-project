package com.example.inventory.messaging;

import com.example.inventory.service.AllocationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class InventoryEventListener {
	private final AllocationService allocationService;

	public InventoryEventListener(AllocationService allocationService) {
		this.allocationService = allocationService;
	}

	@KafkaListener(topics = "order.events", groupId = "inventory-service-group")
	public void onOrderEvent(Map event) {
		if ("ORDER_CREATED".equals(event.get("event"))) {
			allocationService.handleOrderCreated(event);
		}
	}

	@KafkaListener(topics = "shipment.events", groupId = "inventory-service-group")
	public void onShipmentEvent(Map event) {
		allocationService.handleShipmentEvent(event);
	}
}