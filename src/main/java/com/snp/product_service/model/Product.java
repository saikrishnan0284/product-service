package com.snp.product_service.model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@ToString
public class Product {

	private String id;
	private String name;
	private String skuCode;
	private String description;
	private BigDecimal price;
}
