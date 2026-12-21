package com.ecomm.app.exception;

import org.springframework.http.HttpStatus;

public class AppException extends  RuntimeException {
	
	public  HttpStatus httpStatus;
	
	public  AppException(String message ,HttpStatus httpStatus ) {
		super(message);
		this.httpStatus=httpStatus;
	}
	
	public HttpStatus gethttpstatus() {
		return httpStatus;
	}
	
	

}
