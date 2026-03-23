package com.snp.product_service.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Field;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;

import com.snp.product_service.client.InventoryClient;

import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;

class WebClientConfigUnitTest {

	private WebClientConfig config;

	@BeforeEach
	void setUp() {
		config = new WebClientConfig();
	}

	@Test
	void beans_use_configured_baseUrls_and_proxies_work() throws Exception {
		try (MockWebServer inv = new MockWebServer()) {

			inv.start();

			String inventoryUrl = "http://localhost:" + inv.getPort();

			// Inject @Value fields using reflection
			setField(config, "inventoryUrl", inventoryUrl);

			// Build beans manually
			WebClient invClient = config.webClient(); // @Primary bean
			InventoryClient inventoryProxy = config.inventoryuClient(invClient);

			// Assert base urls by making simple requests through WebClients
			inv.enqueue(new MockResponse().setResponseCode(200).setBody("INVENTORY OK"));

			String ping1 = invClient.get().uri("/ping").retrieve().bodyToMono(String.class).block();

			assertThat(ping1).isEqualTo("INVENTORY OK");

			assertThat(inv.takeRequest().getPath()).isEqualTo("/ping");

			// Optionally, verify a proxy method too (adjust to your interface)
			// For example, if InventoryClient has a GET /api/inventory endpoint:
			inv.enqueue(new MockResponse().setResponseCode(200).setBody("[]").addHeader("Content-Type",
					"application/json"));
			inventoryProxy.getAllProducts();
		}
	}

	private static void setField(Object target, String name, Object value) throws Exception {
		Field f = target.getClass().getDeclaredField(name);
		f.setAccessible(true);
		f.set(target, value);
	}
}