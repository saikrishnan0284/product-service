package com.snp.product_service.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.snp.product_service.dto.ProductData;
import com.snp.product_service.dto.ProductResponse;
import com.snp.product_service.model.Product;

class InventoryClientTest {

	private InventoryClient inventoryClient;

	@BeforeEach
	void setUp() {
		inventoryClient = Mockito.mock(InventoryClient.class);
	}

	@Test
	void saveProduct_shouldReturnProductResponse() {

		Product product = new Product("1", "Laptop", "SKU123", "Gaming Laptop", new BigDecimal("1500.0"));
		ProductResponse response = new ProductResponse("1", "Laptop", "SKU123", "Gaming Laptop",
				new BigDecimal("1500.0"));

		when(inventoryClient.saveProduct(product)).thenReturn(response);

		ProductResponse result = inventoryClient.saveProduct(product);

		assertNotNull(result);
		assertEquals("1", result.id());
		assertEquals("Laptop", result.name());

		verify(inventoryClient, times(1)).saveProduct(product);
	}

	@Test
	void getAllProducts_shouldReturnListOfProducts() {

		List<ProductData> products = List.of(
				new ProductData("1", "Laptop", "SKU1", "Gaming Laptop", new BigDecimal("1500.0"),2l),
				new ProductData("2", "Phone", "SKU2", "Smart Phone", new BigDecimal("800.0"),4l));

		when(inventoryClient.getAllProducts()).thenReturn(products);

		List<ProductData> result = inventoryClient.getAllProducts();

		assertEquals(2, result.size());
		assertEquals("Laptop", result.get(0).getName());

		verify(inventoryClient, times(1)).getAllProducts();
	}

	@Test
	void saveProduct_shouldThrowException_whenClientFails() {

		Product product = new Product("1", "Laptop", "SKU123", "Gaming Laptop", new BigDecimal("1500.0"));

		when(inventoryClient.saveProduct(product)).thenThrow(new RuntimeException("Inventory service error"));

		RuntimeException exception = assertThrows(RuntimeException.class, () -> inventoryClient.saveProduct(product));

		assertEquals("Inventory service error", exception.getMessage());
	}
}
