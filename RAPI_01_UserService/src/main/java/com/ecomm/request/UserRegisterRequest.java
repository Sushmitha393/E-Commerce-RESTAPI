package com.ecomm.request;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegisterRequest {
	
	
	
	@NotBlank(message="First name cannot be Empty!")
	private String firstName;
	
	private String lastName;
	
	
	@NotBlank(message="Phone cannot be Empty!")
	@Size(min = 10 ,max = 15 ,message = "required characters are  10-15")
	private String phone;
	
	
	@Past(message="Invalid date value")
	private LocalDate dob;
	
	
	@Email(message="Enter valid Email")
	@NotBlank(message = "Email cannot be empty")
	private String email;
	
	
	@Size(min = 4,max = 10,message = "password should be between 4-10")
	@NotBlank(message = "Password cannot be empty")
	private String password;
	
}
