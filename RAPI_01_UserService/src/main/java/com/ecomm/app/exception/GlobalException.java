package com.ecomm.app.exception;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ecomm.app.response.ApiResponse;

@RestControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(exception=AppException.class)
	public ResponseEntity<?> handleAppException(AppException exception){
		ApiResponse response =new ApiResponse<>(exception.getMessage(), null, exception.getHttpStatus());
		return new ResponseEntity<>(response,exception.getHttpStatus());
		
	}
	
	@ExceptionHandler(exception = MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidations(MethodArgumentNotValidException exception){
		HashMap<String,String> map= new HashMap<>();
		exception.getBindingResult()
		.getFieldErrors()
		.forEach(error->map.put(error.getField(), error.getDefaultMessage()));
		ApiResponse response = new ApiResponse("Validation Failed", map, HttpStatus.BAD_REQUEST);
		return  new  ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	

}
