package com.ecomm.app.service.impl;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.ecomm.app.exception.AppException;
import com.ecomm.app.response.CloudinaryResponse;

@Service
public class CloudinaryService {
	
	
	@Autowired
	private Cloudinary cloudinary;
	
	
	public CloudinaryResponse uploadImage(MultipartFile image) {
		
		CloudinaryResponse response = null;
		
		if(image==null ||image.isEmpty()) {
			throw new AppException("image not found", HttpStatus.NOT_FOUND);
		}
		try {
			Map<Object ,Object>  resp = cloudinary.uploader().upload(image.getBytes(),ObjectUtils.emptyMap());
			String imageUrl=(String) resp.get("secure_url");
			String publicId=(String) resp.get("public_id");
			response=new CloudinaryResponse(imageUrl, publicId);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			throw new AppException("image upload failed", HttpStatus.EXPECTATION_FAILED);
		}
		return response;
	}
	
	public  void deleteImage(String imagePublicId) {
		try {
			cloudinary.uploader().destroy(imagePublicId ,ObjectUtils.emptyMap());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			throw new AppException("image deletetion failed", HttpStatus.BAD_REQUEST);
		}
	}
}
