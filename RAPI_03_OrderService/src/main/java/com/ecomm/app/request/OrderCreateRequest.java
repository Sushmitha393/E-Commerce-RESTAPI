package com.ecomm.app.request;

import lombok.Data;

@Data
public class OrderCreateRequest {
	
	private Integer userId;
	
	private Integer ProductId;
	
	private Integer quantity;

}


