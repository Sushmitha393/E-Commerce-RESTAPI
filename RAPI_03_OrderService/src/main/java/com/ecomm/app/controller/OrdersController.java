package com.ecomm.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.jaxb.SpringDataJaxb.OrderDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecomm.app.dto.OrdersDto;
import com.ecomm.app.dto.ProductDto;
import com.ecomm.app.request.OrderCreateRequest;
import com.ecomm.app.response.ApiResponse;
import com.ecomm.app.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrdersController {
	
	@Autowired
	public OrderService oservice;
	
	@GetMapping("/get")
	public ResponseEntity<?> getAllProducts(){
		List<ProductDto> list = oservice.getAllProduct();
		ApiResponse response = new ApiResponse("data fetched from product service from port 8086", list, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}
	
	@PostMapping("/order")
	public ResponseEntity<?> orderProduct(OrderCreateRequest request){
		OrdersDto odto =  oservice.orderProduct(request);
		ApiResponse response = new ApiResponse("product ordered successfully ", odto, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}
	
	

}
