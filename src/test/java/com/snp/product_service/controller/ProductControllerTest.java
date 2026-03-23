package com.snp.product_service.controller;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.snp.product_service.dto.ProductData;
import com.snp.product_service.dto.ProductRequest;
import com.snp.product_service.dto.ProductResponse;
import com.snp.product_service.service.ProductService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createProduct_shouldReturnCreatedProduct() throws Exception {

        ProductRequest request =
                new ProductRequest("1", "Laptop", "Gaming Laptop", new BigDecimal(1500.0));

        ProductResponse response =
                new ProductResponse("1", "Laptop", "SKU123", "Gaming Laptop", new BigDecimal(1500.0));

        when(productService.createProduct(request)).thenReturn(response);

        mockMvc.perform(post("/api/products/saveProduct")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Laptop"))
                .andExpect(jsonPath("$.skuCode").value("SKU123"));

        verify(productService, times(1)).createProduct(request);
    }

    @Test
    void getProduct_shouldReturnProductById() throws Exception {

        ProductData response =
                new ProductData("1", "Laptop", "SKU123", "Gaming Laptop", new BigDecimal(1500.0),2l);

        when(productService.getProductById("1")).thenReturn(response);

        mockMvc.perform(get("/api/products/getProduct/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Laptop"))
                .andExpect(jsonPath("$.skuCode").value("SKU123"));

        verify(productService, times(1)).getProductById("1");
    }

    @Test
    void getAllProducts_shouldReturnProductList() throws Exception {

        List<ProductData> products = List.of(
                new ProductData("1", "Laptop", "SKU1", "Gaming Laptop", new BigDecimal(1500.0),1l),
                new ProductData("2", "Phone", "SKU2", "Smart Phone", new BigDecimal(800.0),1l)
        );

        when(productService.getAllProducts()).thenReturn(products);

        mockMvc.perform(get("/api/products/getAllProducts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));

        verify(productService, times(1)).getAllProducts();
    }
}
