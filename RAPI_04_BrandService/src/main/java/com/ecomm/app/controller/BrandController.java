package com.ecomm.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ecomm.app.dto.BrandDto;
import com.ecomm.app.request.BrandAddRequest;
import com.ecomm.app.request.UpdateBrandRequest;
import com.ecomm.app.response.ApiResponse;
import com.ecomm.app.service.BrandService;


@RestController
@RequestMapping("/brand")
public class BrandController {
	
	@Autowired
	private BrandService bservice;
	
	
	@PostMapping(
			path= "/add",
			consumes = MediaType.MULTIPART_FORM_DATA_VALUE
			)
	public ResponseEntity<?>addBrand(
			@RequestParam("brandName") String brandName,
	        @RequestParam("since") Integer since,
	        @RequestParam("image") MultipartFile image){
		
		BrandAddRequest request = new BrandAddRequest();
		request.setBrandName(brandName);
		request.setSince(since);
		
		BrandDto bdto =  bservice.addBrand(request,image);
		ApiResponse response = new  ApiResponse<>("brand added successfully", bdto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	
	@GetMapping("/get/{brandId}")
	public ResponseEntity<?> getByBrandId(@PathVariable Integer brandId){
		BrandDto bdto =  bservice.getByBrandId(brandId);
		ApiResponse response = new  ApiResponse<>("brand found successfully", bdto, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}
	
	
	@GetMapping("/get")
	public ResponseEntity<?> getAllBrand(){
		List<BrandDto> bdto =  bservice.getAllBrand();
		ApiResponse response = new  ApiResponse<>(" All brand  found successfully", bdto, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
		
	}
	
	@DeleteMapping("/delete/{brandId}")
	public ResponseEntity<?> deleteBrandById( @PathVariable Integer brandId){
		bservice.deleteBrandById(brandId);
		ApiResponse response = new  ApiResponse<>(" brand deleted successfully",null, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
		
	}
	
	
	@PutMapping(path="/update/{brandId}",
			consumes=MediaType.MULTIPART_FORM_DATA_VALUE
			)
	public ResponseEntity<?> updateBrand(@PathVariable Integer brandId , 
			@RequestParam("brandName") String brandName,
			@RequestParam("since") Integer since,
			@RequestParam("image") MultipartFile image){
		
		UpdateBrandRequest request = new UpdateBrandRequest();
		
		request.setBrandName(brandName);
		request.setSince(since);
		
		BrandDto dto = bservice.updateBrand(brandId, request,image);
		ApiResponse response = new  ApiResponse<>(" brand updated successfully",dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}
	
	
	

}
