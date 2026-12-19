package com.ecomm.app.service;

import java.util.List;

import com.ecomm.app.dto.ProductDto;
import com.ecomm.app.request.ProductAddRequest;
import com.ecomm.app.request.ProductUpdateRequest;

public interface ProductService {
	
	public ProductDto addProduct(ProductAddRequest request);
	
	public ProductDto getProductById(Integer productId);
	
	public List<ProductDto> getAllProduct();
	
	public void deleteProductById(Integer productId);
	
	public ProductDto updateProduct(Integer productId,ProductUpdateRequest request);

}
