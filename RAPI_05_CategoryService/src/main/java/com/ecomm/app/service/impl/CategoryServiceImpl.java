package com.ecomm.app.service.impl;



import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecomm.app.dto.CategoryDto;
import com.ecomm.app.entity.Category;
import com.ecomm.app.exception.AppException;
import com.ecomm.app.repository.CategoryRepository;
import com.ecomm.app.request.CategoryAddRequest;
import com.ecomm.app.request.CategoryUpdateRequest;
import com.ecomm.app.response.CloudinaryResponse;
import com.ecomm.app.service.CategoryService;


@Service
public class CategoryServiceImpl  implements CategoryService{
	
	
	@Autowired
	private ModelMapper mapper;
	
	
	@Autowired
	private CategoryRepository crepo;
	
	@Autowired
	private CloudinaryService cservice;

	@Override
	public CategoryDto addCategory(CategoryAddRequest request,MultipartFile image) {
		
		
		 Category category= mapper.map(request, Category.class);
		 
		 CloudinaryResponse response = cservice.uploadImage(image);
		 category.setCategoryImage(response.getImageUrl());
		 category.setCategoryPublicId(response.getImagePublicId());
		 
		 
		 category=crepo.save(category);
		 CategoryDto dto = mapper.map(category, CategoryDto.class);
		 return  dto;
		 
	}

	@Override
	public CategoryDto getCategoryById(Integer categoryId) {
		Category category = crepo.findById(categoryId).orElseThrow(()->new AppException("category not found", HttpStatus.NOT_FOUND));
		CategoryDto dto =mapper.map(category, CategoryDto.class);
		return dto;
		
	}

	@Override
	public List<CategoryDto> getAllCategory() {
		List<Category> categories= crepo.findAll();
		List<CategoryDto> dtoList = categories.stream()
				.map(category->mapper.map(category, CategoryDto.class))
				.toList();
		return dtoList;
		
	}

	@Override
	public void deleteCategoryById(Integer categoryId) {
		Category category =crepo.findById(categoryId).orElseThrow(()-> new AppException("category not found", HttpStatus.NOT_FOUND));
		cservice.deleteImage(category.getCategoryPublicId());
		crepo.deleteById(categoryId);
		
		
	}

	@Override
	public CategoryDto updateCategory(CategoryUpdateRequest request, Integer categoryId,MultipartFile image) {
		
		Category category = crepo.findById(categoryId).orElseThrow(()->new AppException("category not found", HttpStatus.NOT_FOUND));
		mapper.map(request, category);
		if(image!=null && !image.isEmpty()) {
			if(category.getCategoryPublicId()!=null) {
				cservice.deleteImage(category.getCategoryPublicId());
			}
			CloudinaryResponse response =cservice.uploadImage(image);
			category.setCategoryImage(response.getImageUrl());
			category.setCategoryPublicId(response.getImagePublicId());
			
		}
		
		category=crepo.save(category);
		CategoryDto dto= mapper.map(category, CategoryDto.class);
		return dto;
	}

	

}
