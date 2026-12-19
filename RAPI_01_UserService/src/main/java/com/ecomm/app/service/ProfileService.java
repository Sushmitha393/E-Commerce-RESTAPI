package com.ecomm.app.service;

import org.springframework.web.multipart.MultipartFile;

import com.ecomm.app.dto.ProfileDto;
import com.ecomm.request.ProfileUpdateRequest;

public interface ProfileService {
	
	public ProfileDto updateAccount(Integer profileId, ProfileUpdateRequest request , MultipartFile image);

}
