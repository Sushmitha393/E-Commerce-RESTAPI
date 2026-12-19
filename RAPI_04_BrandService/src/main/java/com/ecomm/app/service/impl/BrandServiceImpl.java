package com.ecomm.app.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.ecomm.app.dto.BrandDto;
import com.ecomm.app.entity.Brand;
import com.ecomm.app.exception.AppException;
import com.ecomm.app.repository.BrandRepository;
import com.ecomm.app.request.BrandAddRequest;
import com.ecomm.app.request.UpdateBrandRequest;
import com.ecomm.app.response.CloudinaryResponse;
import com.ecomm.app.service.BrandService;


@Service
public class BrandServiceImpl implements BrandService {
	
	@Autowired
	private BrandRepository brepo;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private CloudinaryService cloudinaryservice; 

	@Override
	public BrandDto addBrand(BrandAddRequest request ,MultipartFile image) {
		
		Brand brand =  mapper.map(request, Brand.class);
		
	
		
		CloudinaryResponse response =cloudinaryservice.uploadImage(image);
		brand.setBrandLogo(response.getImageUrl());
		brand.setBrandPublicId(response.getImagePublicId());
		
		brand=brepo.save(brand);
		return mapper.map(brand, BrandDto.class);
		
	}

	@Override
	public BrandDto getByBrandId(Integer brandId) {
	      Brand existing =brepo.findById(brandId).orElseThrow(()->new AppException("brand not found", HttpStatus.NOT_FOUND));
	      BrandDto dto = mapper.map(existing, BrandDto.class);
	      return dto;
	}

	@Override
	public List<BrandDto> getAllBrand() {
		List<Brand> list = brepo.findAll();
		List<BrandDto> bdto = list.stream()
				.map(Brand->mapper.map(Brand,BrandDto.class)).toList();
		return bdto;
		
	}

	@Override
	public void deleteBrandById(Integer brandId) {
		Brand brand= brepo.findById(brandId).orElseThrow(()->new AppException(" brand not found", HttpStatus.NOT_FOUND));
		cloudinaryservice.deleteImage(brand.getBrandPublicId());
		brepo.deleteById(brandId);
		
	}

	@Override
	public BrandDto updateBrand(Integer brandId, UpdateBrandRequest request ,MultipartFile image) {
		Brand existing = brepo.findById(brandId).orElseThrow(()->new AppException("brand not found", HttpStatus.NOT_FOUND));
		mapper.map(request, existing);
		if(image!=null &&  !image.isEmpty()) {
			if(existing.getBrandPublicId()!=null) {
				cloudinaryservice.deleteImage(existing.getBrandPublicId());
			}
		}
		CloudinaryResponse response = cloudinaryservice.uploadImage(image);
		existing.setBrandPublicId(response.getImagePublicId());
		existing.setBrandLogo(response.getImageUrl());
		
		existing = brepo.save(existing);
		BrandDto dto = mapper.map(existing, BrandDto.class);
		return dto;
	}
	
	

}
