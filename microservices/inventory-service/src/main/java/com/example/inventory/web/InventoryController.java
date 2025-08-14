package com.example.inventory.web;

import com.example.inventory.dto.AdjustStockRequest;
import com.example.inventory.dto.ProductListItem;
import com.example.inventory.dto.StockResponse;
import com.example.inventory.dto.UploadStockRequest;
import com.example.inventory.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
	private final InventoryService inventoryService;

	public InventoryController(InventoryService inventoryService) {
		this.inventoryService = inventoryService;
	}

	@PostMapping("/upload")
	public ResponseEntity<StockResponse> upload(@RequestBody UploadStockRequest request) {
		return ResponseEntity.ok(inventoryService.uploadStock(request));
	}

	@PostMapping("/adjust")
	public ResponseEntity<StockResponse> adjust(@RequestBody AdjustStockRequest request) {
		return ResponseEntity.ok(inventoryService.adjustStock(request));
	}

	@GetMapping("/{sku}")
	public ResponseEntity<List<StockResponse>> bySku(@PathVariable String sku) {
		return ResponseEntity.ok(inventoryService.getStockBySku(sku));
	}

	@GetMapping("/products")
	public ResponseEntity<List<ProductListItem>> products() {
		return ResponseEntity.ok(inventoryService.listProducts());
	}
}