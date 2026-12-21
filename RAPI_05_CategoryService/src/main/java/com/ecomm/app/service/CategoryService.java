package com.ecomm.app.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.ecomm.app.dto.CategoryDto;
import com.ecomm.app.request.CategoryAddRequest;
import com.ecomm.app.request.CategoryUpdateRequest;

public interface CategoryService {
	
	public CategoryDto addCategory(CategoryAddRequest request,MultipartFile image);
	
	public CategoryDto getCategoryById(Integer categoryId);
	
	public List<CategoryDto> getAllCategory();
	
	public void deleteCategoryById(Integer categoryId);
	
	public CategoryDto updateCategory(CategoryUpdateRequest request ,Integer categoryId,MultipartFile image);

}
