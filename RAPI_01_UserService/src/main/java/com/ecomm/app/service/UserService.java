package com.ecomm.app.service;

import java.util.List;

import com.ecomm.app.dto.UserDto;
import com.ecomm.request.UserLoginRequest;
import com.ecomm.request.UserRegisterRequest;
import com.ecomm.request.UserUpdateRequest;

public interface UserService {
	
	public UserDto signup(UserRegisterRequest request) ;
	
	public UserDto login(UserLoginRequest request);
	
	public UserDto getById(Integer userId);
	
	public List<UserDto> getAll();
	
	public void deleteById(Integer userId);
	
	public UserDto updateUser(Integer userId, UserUpdateRequest request);
	
	

}
