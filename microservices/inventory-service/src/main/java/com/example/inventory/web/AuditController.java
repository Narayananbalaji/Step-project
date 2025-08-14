package com.example.inventory.web;

import com.example.inventory.domain.LocationStock;
import com.example.inventory.domain.StockAudit;
import com.example.inventory.repo.LocationStockRepository;
import com.example.inventory.repo.StockAuditRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/inventory/audit")
public class AuditController {
	private final LocationStockRepository locationStockRepository;
	private final StockAuditRepository stockAuditRepository;

	public AuditController(LocationStockRepository locationStockRepository, StockAuditRepository stockAuditRepository) {
		this.locationStockRepository = locationStockRepository;
		this.stockAuditRepository = stockAuditRepository;
	}

	@PostMapping("/closing")
	@Transactional
	public ResponseEntity<String> closingAudit() {
		List<LocationStock> all = locationStockRepository.findAll();
		for (LocationStock ls : all) {
			StockAudit audit = new StockAudit();
			audit.setProduct(ls.getProduct());
			audit.setLocationCode(ls.getLocationCode());
			audit.setQuantity(ls.getQuantity());
			stockAuditRepository.save(audit);
		}
		return ResponseEntity.ok("Closing stock audit recorded: " + all.size() + " records");
	}
}