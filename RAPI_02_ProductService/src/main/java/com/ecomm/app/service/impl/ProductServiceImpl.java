package com.ecomm.app.service.impl;



import java.util.LinkedHashMap;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ecomm.app.dto.BrandDto;
import com.ecomm.app.dto.ProductDto;
import com.ecomm.app.entity.Product;
import com.ecomm.app.exception.AppException;
import com.ecomm.app.feign.BrandFeignClient;
import com.ecomm.app.repository.ProductRepository;
import com.ecomm.app.request.ProductAddRequest;
import com.ecomm.app.request.ProductUpdateRequest;
import com.ecomm.app.response.ApiResponse;
import com.ecomm.app.service.ProductService;

import feign.FeignException;


@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository prepo;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private BrandFeignClient bfservice;

	@Override
	public ProductDto addProduct(ProductAddRequest request) {
		
		 ApiResponse response;

		    try {
		        response = bfservice.getByBrandId(request.getBrandId());
		    }
		    catch (FeignException.NotFound e) {
		        throw new AppException("brand not found", HttpStatus.NOT_FOUND);
		    }
		
		if(response==null|| response.getData()==null){
			throw new AppException("brand not found", HttpStatus.NOT_FOUND);
			
		}
		LinkedHashMap<Object, Object> map= (LinkedHashMap<Object, Object>)response.getData();
		BrandDto bdto =new BrandDto();
		bdto.setBrandId((Integer)map.get("brandId"));
		bdto.setBrandName((String)map.get("brandName"));
		
		Product product=mapper.map(request, Product.class);
		product.setProductId(null);
		product=prepo.save(product);
		ProductDto dto = mapper.map(product, ProductDto.class);
		return dto;
		
	}

	@Override
	public ProductDto getProductById(Integer productId) {
		Product existing=prepo.findById(productId).orElse(null);
		if(existing==null) {
			throw new AppException("product with this Id not fount", HttpStatus.NOT_FOUND);
		}
		ProductDto dto = mapper.map(existing, ProductDto.class);
		return dto;
		
	}

	@Override
	public List<ProductDto> getAllProduct() {
		List<Product> products = prepo.findAll();
		List<ProductDto> dtos = products.stream()
				.map(product->
				mapper.map(product, ProductDto.class)
				).toList();
		
		return dtos;
		
	}

	@Override
	public void deleteProductById(Integer productId) {
		Product product = prepo.findById(productId).orElse(null);
		if(product==null) {
			throw new AppException("product with this id not present", HttpStatus.BAD_REQUEST);
		}
		prepo.deleteById(productId);
		
	}

	@Override
	public ProductDto updateProduct(Integer productId, ProductUpdateRequest request) {
	  Product existing=prepo.findById(productId).orElse(null);
	  if(existing==null) {
		  throw new AppException("product with this id not found", HttpStatus.NOT_FOUND);
	  }
	  existing= mapper.map(request,Product.class);
	  existing=prepo.save(existing);
	  
	  ProductDto dto= mapper.map(existing, ProductDto.class);
	  return dto;
			  
	}

	
}
