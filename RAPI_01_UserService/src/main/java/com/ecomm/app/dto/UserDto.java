package com.ecomm.app.dto;

import lombok.Data;

@Data
public class UserDto {
	
	private Integer userId;
	
	private String email;
	
	private ProfileDto pdto;
	
	
}
