package com.example.inventory.service;

import com.example.inventory.domain.LocationStock;
import com.example.inventory.domain.Product;
import com.example.inventory.domain.StockAudit;
import com.example.inventory.dto.AdjustStockRequest;
import com.example.inventory.dto.ProductListItem;
import com.example.inventory.dto.StockResponse;
import com.example.inventory.dto.UploadStockRequest;
import com.example.inventory.events.DomainEvent;
import com.example.inventory.messaging.InventoryEventProducer;
import com.example.inventory.repo.LocationStockRepository;
import com.example.inventory.repo.ProductRepository;
import com.example.inventory.repo.StockAuditRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class InventoryService {
	private final ProductRepository productRepository;
	private final LocationStockRepository locationStockRepository;
	private final StockAuditRepository stockAuditRepository;
	private final InventoryEventProducer eventProducer;

	public InventoryService(ProductRepository productRepository,
						  LocationStockRepository locationStockRepository,
						  StockAuditRepository stockAuditRepository,
						  InventoryEventProducer eventProducer) {
		this.productRepository = productRepository;
		this.locationStockRepository = locationStockRepository;
		this.stockAuditRepository = stockAuditRepository;
		this.eventProducer = eventProducer;
	}

	@Transactional
	public StockResponse uploadStock(UploadStockRequest request) {
		Product product = productRepository.findBySku(request.getSku())
				.orElseGet(() -> {
					Product p = new Product();
					p.setSku(request.getSku());
					p.setName(request.getName());
					p.setDescription(request.getDescription());
					p.setPrice(request.getPrice());
					return productRepository.save(p);
				});

		LocationStock locationStock = locationStockRepository
				.findByProduct_SkuAndLocationCode(product.getSku(), request.getLocationCode())
				.orElseGet(() -> {
					LocationStock ls = new LocationStock();
					ls.setProduct(product);
					ls.setLocationCode(request.getLocationCode());
					ls.setQuantity(0);
					return ls;
				});
		locationStock.setQuantity(locationStock.getQuantity() + request.getQuantity());
		locationStockRepository.save(locationStock);

		StockAudit audit = new StockAudit();
		audit.setProduct(product);
		audit.setLocationCode(request.getLocationCode());
		audit.setQuantity(locationStock.getQuantity());
		stockAuditRepository.save(audit);

		Map<String, Object> data = new HashMap<>();
		data.put("sku", product.getSku());
		data.put("locationCode", locationStock.getLocationCode());
		data.put("quantity", request.getQuantity());
		publishEvent("INVENTORY_STOCK_UPLOADED", data);

		return new StockResponse(product.getSku(), product.getName(), product.getPrice(), locationStock.getLocationCode(), locationStock.getQuantity());
	}

	@Transactional
	public StockResponse adjustStock(AdjustStockRequest request) {
		Product product = productRepository.findBySku(request.getSku())
				.orElseThrow(() -> new NoSuchElementException("Product not found"));

		applyMovement(product, request.getFromLocation(), request.getToLocation(), request.getDeltaQuantity());

		Map<String, Object> data = new HashMap<>();
		data.put("sku", product.getSku());
		data.put("fromLocation", request.getFromLocation());
		data.put("toLocation", request.getToLocation());
		data.put("deltaQuantity", request.getDeltaQuantity());
		publishEvent("INVENTORY_STOCK_ADJUSTED", data);

		LocationStock snapshot = locationStockRepository
				.findByProduct_SkuAndLocationCode(product.getSku(), Optional.ofNullable(request.getToLocation()).orElse(request.getFromLocation()))
				.orElseThrow();
		return new StockResponse(product.getSku(), product.getName(), product.getPrice(), snapshot.getLocationCode(), snapshot.getQuantity());
	}

	@Transactional
	public void moveStock(AdjustStockRequest request) {
		Product product = productRepository.findBySku(request.getSku())
				.orElseThrow(() -> new NoSuchElementException("Product not found"));
		applyMovement(product, request.getFromLocation(), request.getToLocation(), request.getDeltaQuantity());
	}

	private void applyMovement(Product product, String fromLocation, String toLocation, Integer quantity) {
		if (fromLocation != null) {
			LocationStock from = locationStockRepository
					.findByProduct_SkuAndLocationCode(product.getSku(), fromLocation)
					.orElseThrow(() -> new NoSuchElementException("From location not found"));
			int newQty = from.getQuantity() - quantity;
			if (newQty < 0) throw new IllegalStateException("Insufficient stock at fromLocation");
			from.setQuantity(newQty);
			locationStockRepository.save(from);
			StockAudit audit = new StockAudit();
			audit.setProduct(product);
			audit.setLocationCode(from.getLocationCode());
			audit.setQuantity(from.getQuantity());
			stockAuditRepository.save(audit);
		}
		if (toLocation != null) {
			LocationStock to = locationStockRepository
					.findByProduct_SkuAndLocationCode(product.getSku(), toLocation)
					.orElseGet(() -> {
						LocationStock ls = new LocationStock();
						ls.setProduct(product);
						ls.setLocationCode(toLocation);
						ls.setQuantity(0);
						return ls;
					});
			to.setQuantity(to.getQuantity() + quantity);
			locationStockRepository.save(to);
			StockAudit audit = new StockAudit();
			audit.setProduct(product);
			audit.setLocationCode(to.getLocationCode());
			audit.setQuantity(to.getQuantity());
			stockAuditRepository.save(audit);
		}
	}

	@Transactional(readOnly = true)
	public List<StockResponse> getStockBySku(String sku) {
		List<LocationStock> stocks = locationStockRepository.findByProduct_Sku(sku);
		return stocks.stream()
				.map(ls -> new StockResponse(ls.getProduct().getSku(), ls.getProduct().getName(), ls.getProduct().getPrice(), ls.getLocationCode(), ls.getQuantity()))
				.collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	public List<ProductListItem> listProducts() {
		return productRepository.findAll().stream().map(p -> {
			int total = locationStockRepository.findByProduct(p).stream().mapToInt(LocationStock::getQuantity).sum();
			return new ProductListItem(p.getSku(), p.getName(), p.getPrice(), total);
		}).collect(Collectors.toList());
	}

	private void publishEvent(String type, Map<String, Object> data) {
		DomainEvent event = new DomainEvent(UUID.randomUUID().toString(), type, Instant.now(), data);
		eventProducer.sendEvent(event);
	}
}