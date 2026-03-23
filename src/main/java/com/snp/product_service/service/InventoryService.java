package com.snp.product_service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.snp.product_service.client.InventoryClient;
import com.snp.product_service.dto.ProductResponse;
import com.snp.product_service.exception.InventoryServiceUnavailableException;
import com.snp.product_service.model.Product;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

public class InventoryService {
	private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

	@Autowired
	private InventoryClient inventoryClient;

	@CircuitBreaker(name = "inventory", fallbackMethod = "inventoryServiceUnavailable")
	@Retry(name = "inventory")
	public ProductResponse saveProductToInventory(Product product) {
		log.debug("saveProductToInventory : ");
		return inventoryClient.saveProduct(product);
	}

	public boolean inventoryServiceUnavailable(String skuCode, Integer quantity, Throwable throwable) {
		log.info("Cannot get inventory for skuCode {} failure reason: {}", skuCode, throwable.getMessage());
		throw new InventoryServiceUnavailableException("Inventory service unavailable while checking SKU: " + skuCode,
				throwable);
	}

}
