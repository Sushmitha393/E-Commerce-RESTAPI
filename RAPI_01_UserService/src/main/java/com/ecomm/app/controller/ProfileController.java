
package com.ecomm.app.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ecomm.app.dto.ProfileDto;
import com.ecomm.app.response.ApiResponse;
import com.ecomm.app.service.ProfileService;
import com.ecomm.request.ProfileUpdateRequest;

@RestController
@RequestMapping("/profile")
public class ProfileController {
	
	@Autowired
	private  ProfileService pservice;

    @PutMapping(
        path = "/update/{profileId}",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> updateAccount(
            @PathVariable Integer profileId,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("phone") String phone,
            @RequestParam("dob") LocalDate dob,
            @RequestParam("image") MultipartFile image) {
    	
    	ProfileUpdateRequest request = new ProfileUpdateRequest();
    	request.setFirstName(firstName);
    	request.setLastName(lastName);
    	request.setPhone(phone);
    	request.setDob(dob);
    	
    	ProfileDto pdto = pservice.updateAccount(profileId,request,image);
    	
    	ApiResponse response = new ApiResponse<>("updated succsessfully", pdto, HttpStatus.OK);
    	return ResponseEntity .ok(response);

       
    }
}
