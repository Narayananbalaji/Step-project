package com.example.inventory.service;

import com.example.inventory.domain.OrderAllocation;
import com.example.inventory.domain.OrderAllocationItem;
import com.example.inventory.dto.AdjustStockRequest;
import com.example.inventory.repo.OrderAllocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class AllocationService {
	private final OrderAllocationRepository allocationRepository;
	private final InventoryService inventoryService;

	public AllocationService(OrderAllocationRepository allocationRepository, InventoryService inventoryService) {
		this.allocationRepository = allocationRepository;
		this.inventoryService = inventoryService;
	}

	@Transactional
	public void handleOrderCreated(Map event) {
		Long orderId = Long.valueOf(event.get("orderId").toString());
		List<Map> items = (List<Map>) event.get("items");
		OrderAllocation allocation = allocationRepository.findByOrderId(orderId).orElseGet(() -> {
			OrderAllocation oa = new OrderAllocation();
			oa.setOrderId(orderId);
			oa.setStatus("ALLOCATED");
			return allocationRepository.save(oa);
		});
		allocation.getItems().clear();
		for (Map i : items) {
			OrderAllocationItem item = new OrderAllocationItem();
			item.setAllocation(allocation);
			item.setSku(i.get("sku").toString());
			item.setQuantity(Integer.valueOf(i.get("quantity").toString()));
			allocation.getItems().add(item);
		}
		allocationRepository.save(allocation);

		// Adjust stock: move from WH to ALLOC per item
		for (Map i : items) {
			AdjustStockRequest req = new AdjustStockRequest();
			req.setSku(i.get("sku").toString());
			req.setFromLocation("WH");
			req.setToLocation("ALLOC");
			req.setDeltaQuantity(Integer.valueOf(i.get("quantity").toString()));
			inventoryService.moveStock(req);
		}
	}

	@Transactional
	public void handleShipmentEvent(Map event) {
		String type = event.get("event").toString();
		Long orderId = Long.valueOf(event.get("orderId").toString());
		OrderAllocation allocation = allocationRepository.findByOrderId(orderId)
				.orElseThrow(() -> new NoSuchElementException("Allocation not found for order " + orderId));
		String from;
		String to;
		switch (type) {
			case "SHIPMENT_DISPATCHED":
				from = "ALLOC"; to = "TRANSIT"; allocation.setStatus("DISPATCHED"); break;
			case "SHIPMENT_OUT_FOR_DELIVERY":
				from = "TRANSIT"; to = "OFD"; allocation.setStatus("OFD"); break;
			case "SHIPMENT_DELIVERED":
				from = "OFD"; to = "CUSTOMER"; allocation.setStatus("DELIVERED"); break;
			default:
				return;
		}
		allocationRepository.save(allocation);
		for (OrderAllocationItem item : allocation.getItems()) {
			AdjustStockRequest req = new AdjustStockRequest();
			req.setSku(item.getSku());
			req.setFromLocation(from);
			req.setToLocation(to);
			req.setDeltaQuantity(item.getQuantity());
			inventoryService.moveStock(req);
		}
	}
}