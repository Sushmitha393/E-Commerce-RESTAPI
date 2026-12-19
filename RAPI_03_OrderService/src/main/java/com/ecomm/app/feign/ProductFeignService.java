package com.ecomm.app.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ecomm.app.response.ApiResponse;

@FeignClient(name="PRODUCT-SERVICE" , url="http://localhost:8086/product")
public interface ProductFeignService {
	
	
	@GetMapping("/get")
	public ApiResponse getAllProduct();
	
	
	
	@GetMapping("/get/{productId}")
	public ApiResponse getProductById(  @PathVariable  Integer  productId);

}
