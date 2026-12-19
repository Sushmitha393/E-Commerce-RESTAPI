package com.ecomm.app.request;

import lombok.Data;

@Data
public class ProductAddRequest {
	
	private String productName;
	
	private Double productPrice;
	
	
	private Integer brandId;

}


