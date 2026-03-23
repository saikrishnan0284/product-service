package com.snp.product_service.controller;

import java.math.BigDecimal;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.snp.product_service.dto.ProductData;
import com.snp.product_service.dto.ProductRequest;
import com.snp.product_service.dto.ProductResponse;
import com.snp.product_service.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Product API")
public class ProductController {
	private static final Logger log = LoggerFactory.getLogger(ProductController.class);
	@Autowired
	private ProductService service;

	@PostMapping("/saveProduct")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Create a new Product", description = "Creates a product with provided details")
	public ProductResponse createProduct(@RequestBody ProductRequest request) {
		log.info("Product received: {}", request.id());
		return service.createProduct(request);
	}

	@GetMapping("/getProduct/{id}")
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Fetch a Order by Id", description = "Fetch requested Order detaisl based on Order Id Provided")
	@Cacheable(value = "products", key = "#id")
	public ProductData getProduct(@PathVariable String id) {
		log.info("Product requested with id: {}", id);
		return service.getProductById(id);
	}

	@GetMapping("/getAllProducts")
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Fetch all Orders", description = "Find all the Orders with details")
	public List<ProductData> getAllProducts() {
		log.info("Received requested to fetch all products");
		return service.getAllProducts();
		
		
	}

}
