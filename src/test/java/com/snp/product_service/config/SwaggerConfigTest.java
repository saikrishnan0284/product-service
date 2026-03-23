package com.snp.product_service.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

class SwaggerConfigTest {

	@Test
	void customOpenAPI_shouldReturnConfiguredOpenAPI() {
		// Arrange
		SwaggerConfig config = new SwaggerConfig();

		// Act
		OpenAPI openAPI = config.customOpenAPI();

		// Assert
		assertNotNull(openAPI, "OpenAPI bean must not be null");

		Info info = openAPI.getInfo();
		assertNotNull(info, "Info object must not be null");

		assertEquals("Order Service API", info.getTitle());
		assertEquals("1.0.0", info.getVersion());
		assertEquals("API documentation for Order Service", info.getDescription());
	}
}