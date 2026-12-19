package com.ecomm.app.service.Impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecomm.app.dto.ProfileDto;
import com.ecomm.app.entity.Profile;
import com.ecomm.app.exception.AppException;
import com.ecomm.app.repository.ProfileRepository;
import com.ecomm.app.response.CloudinaryResponse;
import com.ecomm.app.service.ProfileService;
import com.ecomm.request.ProfileUpdateRequest;

@Service
public class ProfileServiceImpl  implements ProfileService{
	
	
	@Autowired
	private ProfileRepository prepo;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private CloudinaryService cservice;
	

	@Override
	public ProfileDto updateAccount(Integer profileId, ProfileUpdateRequest request, MultipartFile image) {
		 Profile p= prepo.findById(profileId).orElseThrow(()->new AppException("profile with thi sid not found", HttpStatus.NOT_FOUND)); 
		 mapper.map(request, p);
		 
		 if(image!=null  && !image.isEmpty()) {
			 if(p.getImagePublicId()!=null) {
				 cservice.deleteImage(p.getImagePublicId());
				  
			 } 
			 
		 }
		 CloudinaryResponse response = cservice.uploadImage(image);
		 p.setImageUrl(response.getImageUrl());
		 p.setImagePublicId(response.getImagePublicId());
		 
		 p=  prepo.save(p);
		 
		 return mapper.map(p,ProfileDto.class);
		
		 
	}

}
