package com.snp.product_service.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.snp.product_service.client.InventoryClient;
import com.snp.product_service.dto.ProductData;
import com.snp.product_service.dto.ProductRequest;
import com.snp.product_service.dto.ProductResponse;
import com.snp.product_service.model.Product;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@AllArgsConstructor
@NoArgsConstructor
public class ProductService {
	@Autowired
	private InventoryClient inventoryClient;

	public ProductResponse createProduct(ProductRequest request) {
		String skuCode = UUID.randomUUID().toString();
		Product product = new Product(request.id(), request.name(), skuCode, request.description(), request.price());
		inventoryClient.saveProduct(product);
		log.info("Product created successfully");
		return new ProductResponse(product.getId(), product.getName(), product.getSkuCode(), product.getDescription(),
				product.getPrice());
	}

	public List<ProductData> getAllProducts() {
		return inventoryClient.getAllProducts();
	}

	public ProductData getProductById(String id) {

		return getAllProducts().stream().filter(product -> product.getId().equals(id)).map(product -> product)
				.findFirst().orElseThrow(() -> new RuntimeException("Product not found"));
	}

}
