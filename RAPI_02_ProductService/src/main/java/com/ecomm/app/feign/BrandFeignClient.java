package com.ecomm.app.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ecomm.app.response.ApiResponse;



@FeignClient(name="BRAND-SERVICE"  ,url="http://localhost:8088/brand")
public interface BrandFeignClient {
	
	@GetMapping("/get/{brandId}")
	public ApiResponse getByBrandId(@PathVariable Integer brandId );

}
