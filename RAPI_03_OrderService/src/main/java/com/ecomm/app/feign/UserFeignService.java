package com.ecomm.app.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ecomm.app.response.ApiResponse;

@FeignClient(name="USER-SERVICE"  , url="http://localhost:8085/user"  )
public interface UserFeignService {
	
	
	@GetMapping("/get/{userId}")
	public ApiResponse getbyId(@PathVariable Integer  userId);
	

}
