package com.snp.product_service.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.snp.product_service.client.InventoryClient;
import com.snp.product_service.dto.ProductData;
import com.snp.product_service.dto.ProductRequest;
import com.snp.product_service.dto.ProductResponse;
import com.snp.product_service.model.Product;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

	@Mock
	private InventoryClient inventoryClient;

	@InjectMocks
	private ProductService productService;

	private ProductRequest request;

	@BeforeEach
	void setUp() {
		request = new ProductRequest("1", "Laptop", "Gaming Laptop", new BigDecimal("1500.0"));
	}

	@Test
	void createProduct_shouldCreateAndSaveProduct() {

		// Act
		ProductResponse response = productService.createProduct(request);

		// Assert
		assertNotNull(response);
		assertEquals(request.id(), response.id());
		assertEquals(request.name(), response.name());
		assertEquals(request.description(), response.description());
		assertEquals(request.price(), response.price());
		assertNotNull(response.skuCode());

		verify(inventoryClient, times(1)).saveProduct(any(Product.class));
	}

	@Test
	void getAllProducts_shouldReturnProductsFromInventoryClient() {

		// Arrange
		List<ProductData> products = List.of(
				new ProductData("1", "Laptop", "SKU1", "Gaming Laptop", new BigDecimal("1500.0"), 2l),
				new ProductData("2", "Phone", "SKU2", "Smart Phone", new BigDecimal("800.0"), 4l));

		when(inventoryClient.getAllProducts()).thenReturn(products);

		// Act
		List<ProductData> result = productService.getAllProducts();

		// Assert
		assertEquals(2, result.size());
		assertEquals("Laptop", result.get(0).getName());

		verify(inventoryClient, times(1)).getAllProducts();
	}

	@Test
	void getProductById_shouldReturnProduct_whenIdExists() {

		// Arrange
		ProductData product1 = new ProductData("1", "Laptop", "SKU1", "Gaming Laptop", new BigDecimal("1500.0"), 2l);
		ProductData product2 = new ProductData("2", "Phone", "SKU2", "Smart Phone", new BigDecimal("800.0"), 4l);

		when(inventoryClient.getAllProducts()).thenReturn(List.of(product1, product2));

		// Act
		ProductData result = productService.getProductById("2");

		// Assert
		assertNotNull(result);
		assertEquals("2", result.getId());
		assertEquals("Phone", result.getName());
	}

	@Test
	void getProductById_shouldThrowException_whenProductNotFound() {

		// Arrange
		ProductData product = new ProductData("1", "Laptop", "SKU1", "Gaming Laptop", new BigDecimal("1500.0"), 1l);

		when(inventoryClient.getAllProducts()).thenReturn(List.of(product));

		// Act + Assert
		RuntimeException exception = assertThrows(RuntimeException.class, () -> productService.getProductById("99"));

		assertEquals("Product not found", exception.getMessage());
	}
}