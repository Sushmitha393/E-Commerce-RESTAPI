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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ecomm.app.dto.CategoryDto;
import com.ecomm.app.request.CategoryAddRequest;
import com.ecomm.app.request.CategoryUpdateRequest;
import com.ecomm.app.response.ApiResponse;
import com.ecomm.app.service.CategoryService;

@RestController
@RequestMapping("/category")
public class CategoryController {
	
	@Autowired
	private CategoryService cservice;
	
	
	
	@PostMapping( 
			path="/add",
			consumes= MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?>  addCategory(
			@RequestParam("categoryName") String categoryName,
			@RequestParam("parentCategory")Integer parentCategory,
			@RequestParam("image")MultipartFile image ){
		
		CategoryAddRequest request= new CategoryAddRequest();
		request.setCategoryName(categoryName);
		request.setParentCategory(parentCategory);
		CategoryDto dto = cservice.addCategory(request,image);
		ApiResponse response = new  ApiResponse<>("category added successfully", dto, HttpStatus.ACCEPTED);
		return  ResponseEntity.ok(response);
		
	}
	
	
	@GetMapping("/get/{categoryId}")
	public ResponseEntity<?> getCategoryById( @PathVariable("categoryId")Integer categoryId){
		CategoryDto dto = cservice.getCategoryById(categoryId);
		ApiResponse response = new ApiResponse("category found successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/get")
	public ResponseEntity<?> getAllCategory(){
		List<CategoryDto> dto = cservice.getAllCategory();
		ApiResponse response = new ApiResponse(" All the categories found successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/delete/{categoryId}")
	public ResponseEntity<?> deleteCategoryById(Integer categoryId){
		 cservice.deleteCategoryById(categoryId);
		ApiResponse response = new ApiResponse(" category deleted successfully", null, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping(path="/update/{categoryId}",
			 consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> updateCategory(@RequestParam("categoryName") String categoryName,
			@RequestParam("parentCategory")Integer parentCategory,
			@PathVariable Integer categoryId,
			@RequestParam("image")MultipartFile image ){
		
		CategoryUpdateRequest request = new CategoryUpdateRequest();
		request.setCategoryName(categoryName);
		request.setParentCategory(parentCategory);
		
		CategoryDto dto = cservice.updateCategory(request, categoryId,image);
		ApiResponse response = new ApiResponse(" category updated successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	

}
