package com.ecomm.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecomm.app.dto.ProductDto;
import com.ecomm.app.request.ProductAddRequest;
import com.ecomm.app.request.ProductUpdateRequest;
import com.ecomm.app.response.ApiResponse;
import com.ecomm.app.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	
	@Autowired
	private ProductService pservice;
	
	@PostMapping("/add")
	public ResponseEntity<?>addProduct(@RequestBody ProductAddRequest request){
		ProductDto dto=pservice.addProduct(request);
		ApiResponse response =new ApiResponse("product added successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
		
	}
	
	@GetMapping("/get/{productId}")
	public ResponseEntity<?> getProductById(@PathVariable Integer productId){
		ProductDto dto=pservice.getProductById(productId);
		ApiResponse response =new ApiResponse("product found successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
		
	}
	
	@GetMapping("/get")
	public ResponseEntity<?> getAllProduct(){
		List<ProductDto> dtos = pservice.getAllProduct();
		ApiResponse response =new ApiResponse("All products found successfully", dtos, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	
	@DeleteMapping("/delete/{productId}")
	public ResponseEntity<?> deleteProductById(@PathVariable Integer productId){
		pservice.deleteProductById(productId);
		ApiResponse response =new ApiResponse("product deleted successfully",null, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
		
	}
	
	@PutMapping("/update/{productId}")
	public ResponseEntity<?> updateProduct(@PathVariable Integer productId ,ProductUpdateRequest request){
		ProductDto dto= pservice.updateProduct(productId, request);
		ApiResponse response =new ApiResponse("product updated successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	
	
	

}
