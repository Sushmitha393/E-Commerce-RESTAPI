package com.ecomm.app.dto;

import lombok.Data;

@Data
public class OrdersDto {
	
	private Integer OrderId;
	
	private Integer quantity;
	
	private ProductDto pdto;
	
	private UserDto udto;
	
	private double totalprice;

}
