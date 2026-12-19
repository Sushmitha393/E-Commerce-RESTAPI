package com.ecomm.request;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data

public class ProfileUpdateRequest {
	
	private String firstName;
	
	private String lastName;
	
	private String phone;
	
	private LocalDate dob;	

}
