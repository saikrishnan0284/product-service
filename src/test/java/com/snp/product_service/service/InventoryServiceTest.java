package com.snp.product_service.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.snp.product_service.client.InventoryClient;
import com.snp.product_service.dto.ProductResponse;
import com.snp.product_service.exception.InventoryServiceUnavailableException;
import com.snp.product_service.model.Product;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

	@Mock
	private InventoryClient inventoryClient;

	@InjectMocks
	private InventoryService inventoryService;

	private Product product;
	private ProductResponse productResponse;

	@BeforeEach
	void setUp() {
		product = new Product("1024", "SKU-1234", "Harry Potter", "A chidlren book navel", new BigDecimal("19999.99"));
		productResponse = new ProductResponse(product.getId(), product.getName(), product.getSkuCode(),
				product.getDescription(), product.getPrice());
	}

	@Test
	void testSaveProductToInventory_Success() {
		// Arrange
		when(inventoryClient.saveProduct(product)).thenReturn(productResponse);

		// Act
		ProductResponse response = inventoryService.saveProductToInventory(product);
		System.out.println(" ----------------- " + response);

		// Assert
		assertNotNull(response);
		assertEquals(productResponse, response);
		verify(inventoryClient, times(1)).saveProduct(product);
	}

	@Test
	void testSaveProductToInventory_WhenClientThrowsException() {
		// Arrange
		when(inventoryClient.saveProduct(product)).thenThrow(new RuntimeException("Inventory service error"));

		// Act & Assert
		RuntimeException exception = assertThrows(RuntimeException.class,
				() -> inventoryService.saveProductToInventory(product));

		assertEquals("Inventory service error", exception.getMessage());
		verify(inventoryClient, times(1)).saveProduct(product);
	}

	@Test
	void testInventoryServiceUnavailable_ShouldThrowException() {
		// Arrange
		String skuCode = "SKU123";
		Integer quantity = 10;
		Throwable throwable = new RuntimeException("Service down");

		// Act & Assert
		InventoryServiceUnavailableException exception = assertThrows(InventoryServiceUnavailableException.class,
				() -> inventoryService.inventoryServiceUnavailable(skuCode, quantity, throwable));

		assertTrue(exception.getMessage().contains("Inventory service unavailable while checking SKU: " + skuCode));
		assertEquals(throwable, exception.getCause());
	}
}