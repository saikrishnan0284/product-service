package com.snp.product_service.client;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;

import com.snp.product_service.dto.ProductData;
import com.snp.product_service.dto.ProductResponse;
import com.snp.product_service.model.Product;

public interface InventoryClient {
	Logger log = LoggerFactory.getLogger(InventoryClient.class);

	@PostExchange("/api/inventory/new")
	ProductResponse saveProduct(@RequestBody Product product);

	@GetExchange("/api/inventory/getAllProducts")
	List<ProductData> getAllProducts();

}
