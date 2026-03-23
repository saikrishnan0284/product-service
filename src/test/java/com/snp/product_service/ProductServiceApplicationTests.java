package com.snp.product_service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProductServiceApplicationTest {

	@Test
	void contextLoads() {
		// This test will fail if the application context cannot start
	}

	@Test
	void mainMethodRunsSuccessfully() {
		assertDoesNotThrow(() -> ProductServiceApplication.main(new String[] {}));
	}
}