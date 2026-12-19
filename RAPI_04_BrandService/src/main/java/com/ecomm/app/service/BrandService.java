package com.ecomm.app.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.ecomm.app.dto.BrandDto;
import com.ecomm.app.request.BrandAddRequest;
import com.ecomm.app.request.UpdateBrandRequest;

public interface BrandService {
	
	public BrandDto addBrand(BrandAddRequest request,MultipartFile image);
	
	public BrandDto getByBrandId(Integer brandId);
	
	public List<BrandDto> getAllBrand();
	
	public  void deleteBrandById(Integer brandId);
	
	public BrandDto updateBrand(Integer brandId, UpdateBrandRequest request ,MultipartFile image);

}
