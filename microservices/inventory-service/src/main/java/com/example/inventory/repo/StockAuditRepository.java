package com.example.inventory.repo;

import com.example.inventory.domain.StockAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockAuditRepository extends JpaRepository<StockAudit, Long> {
}