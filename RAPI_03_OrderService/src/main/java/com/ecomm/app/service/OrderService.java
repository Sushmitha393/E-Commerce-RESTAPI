package com.ecomm.app.service;

import java.util.List;

import com.ecomm.app.dto.OrdersDto;
import com.ecomm.app.dto.ProductDto;
import com.ecomm.app.request.OrderCreateRequest;

public interface OrderService {
	
	public List<ProductDto> getAllProduct();
	
	public OrdersDto orderProduct(OrderCreateRequest request);

}
