package com.example.inventory.repo;

import com.example.inventory.domain.LocationStock;
import com.example.inventory.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LocationStockRepository extends JpaRepository<LocationStock, Long> {
	Optional<LocationStock> findByProduct_SkuAndLocationCode(String sku, String locationCode);
	List<LocationStock> findByProduct_Sku(String sku);
	List<LocationStock> findByProduct(Product product);
}