package com.ecomm.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecomm.app.dto.UserDto;
import com.ecomm.app.response.ApiResponse;
import com.ecomm.app.service.UserService;
import com.ecomm.request.UserLoginRequest;
import com.ecomm.request.UserRegisterRequest;
import com.ecomm.request.UserUpdateRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {
	
	
	@Autowired
	private  UserService uservice;
	
	@PostMapping("/create")
	public  ResponseEntity<?>  signup( @Valid @RequestBody UserRegisterRequest request){
		UserDto dto = uservice.signup(request);
		ApiResponse response = new ApiResponse("register success", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserLoginRequest request){
		UserDto dto=uservice.login(request);
		ApiResponse response = new ApiResponse("login success", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	@GetMapping("/get/{userId}")
	public ResponseEntity<?> getbyId(@PathVariable Integer userId){
		 UserDto dto =uservice.getById(userId);
		 ApiResponse response = new ApiResponse("user found successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	
	@GetMapping("/get")
	public ResponseEntity<?> getAll(){
		List<UserDto> dtos = uservice.getAll();
		ApiResponse response = new ApiResponse("All users found successfully", dtos, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
		
	}
	
	
	@DeleteMapping("/delete/{userId}")
	public ResponseEntity<?> deleteById(@PathVariable Integer userId){
		uservice.deleteById(userId);
		ApiResponse response = new ApiResponse("user deleted successfully", null, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
		
	}
	
	
	@PutMapping("/update/{userId}")
	public ResponseEntity<?> updateUser(@PathVariable Integer userId , @RequestBody UserUpdateRequest request){
	 UserDto dto= uservice.updateUser(userId, request);
	 ApiResponse response = new ApiResponse("user updated successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);	
		
	}
	
	
		
}
