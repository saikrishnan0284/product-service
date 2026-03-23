package com.snp.product_service.dto;

import com.snp.product_service.dto.OrderRequest.UserDetails;
import com.snp.product_service.model.Product;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class ProductOrderRequest {
	private Product product;
	private Integer quantity;
	private UserDetails userDetails;

}
