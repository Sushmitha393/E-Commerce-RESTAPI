package com.ecomm.app.service.impl;

import java.util.LinkedHashMap;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.stereotype.Service;

import com.ecomm.app.dto.OrdersDto;
import com.ecomm.app.dto.ProductDto;
import com.ecomm.app.dto.UserDto;
import com.ecomm.app.entity.Orders;
import com.ecomm.app.feign.ProductFeignService;
import com.ecomm.app.feign.UserFeignService;
import com.ecomm.app.repository.OrderRepository;
import com.ecomm.app.request.OrderCreateRequest;
import com.ecomm.app.response.ApiResponse;
import com.ecomm.app.service.OrderService;


@Service
public class OrderServiceImpl implements  OrderService{
	
	
	@Autowired
	 private OrderRepository orepo;
	
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private ProductFeignService pfservice;
	
	
	@Autowired
	private UserFeignService ufservice;
	
	
	@Override
	public List<ProductDto> getAllProduct() {
		ApiResponse response = pfservice.getAllProduct();
		List<ProductDto> dtolist= (List<ProductDto>) response.getData();
		return  dtolist;	
	}
	
	


	@Override
	public OrdersDto orderProduct(OrderCreateRequest request) {
		
		ApiResponse response = ufservice.getbyId(request.getUserId());
		LinkedHashMap<Object, Object> map1 = (LinkedHashMap<Object, Object>) response.getData();
		UserDto udto = new UserDto();
		udto.setUserId((Integer)map1.get("userId"));
		udto.setEmail((String)map1.get("email"));
		
		response = pfservice.getProductById(request.getProductId());
		LinkedHashMap<Object, Object> map2 = (LinkedHashMap<Object, Object>) response.getData();
		ProductDto pdto = new ProductDto();
		pdto.setProductId((Integer)map2.get("productId"));
		pdto.setProductName((String)map2.get("productName"));
		pdto.setProductPrice((Double)map2.get("productPrice"));
		
	    Orders o= new Orders();
	    o.setProductId(request.getProductId());
	    o.setQuantity(request.getQuantity());
	    o.setUserId(request.getUserId());
	    o.setTotalPrice(o.getQuantity() * pdto.getProductPrice());
	    
	    o= orepo.save(o);
	    
	    OrdersDto odto = mapper.map(o, OrdersDto.class);
	    odto.setPdto(pdto);
	    odto.setUdto(udto);
	    return odto;
	   	
	}	

}
