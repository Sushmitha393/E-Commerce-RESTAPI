package com.ecomm.app.service.Impl;

import com.ecomm.app.config.AppConfig;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ecomm.app.dto.ProfileDto;
import com.ecomm.app.dto.UserDto;
import com.ecomm.app.entity.Profile;
import com.ecomm.app.entity.User;
import com.ecomm.app.exception.AppException;
import com.ecomm.app.repository.ProfileRepository;
import com.ecomm.app.repository.UserRepository;
import com.ecomm.app.service.UserService;
import com.ecomm.request.UserLoginRequest;
import com.ecomm.request.UserRegisterRequest;
import com.ecomm.request.UserUpdateRequest;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	public UserRepository urepo;

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private ProfileRepository prepo;

	@Override
	public UserDto signup(UserRegisterRequest request) {

//		User user = new User();
//		user.setEmail(request.getEmail());
//		user.setPassword(request.getPassword());
//		user=urepo.save(user);
		User user = mapper.map(request, User.class);
		user = urepo.save(user);

		Profile profile = mapper.map(request, Profile.class);
		profile.setUser(user);
		profile = prepo.save(profile);

		ProfileDto pdto = mapper.map(profile, ProfileDto.class);

		UserDto dto = mapper.map(user, UserDto.class);
		dto.setPdto(pdto);

//		UserDto dto= new UserDto();
//		dto.setEmail(user.getEmail());
//		dto.setUserId(user.getId());

		return dto;
	}

	@Override
	public UserDto login(UserLoginRequest request) {

		User existing = urepo.findByEmail(request.getEmail()).orElse(null);

		// email validation
		if (existing == null) {
			throw new AppException("no user found on this email", HttpStatus.CONFLICT);
		}

		// password validation
		if (!existing.getPassword().equals(request.getPassword())) {
			throw new AppException("Invalid password", HttpStatus.BAD_REQUEST);

		}

//		UserDto dto = new UserDto();
//		dto.setEmail(existing.getEmail());
//		dto.setUserId(existing.getId());
		UserDto dto = mapper.map(existing, UserDto.class);
		return dto;

	}

	@Override
	public UserDto getById(Integer userId) {
		User user = urepo.findById(userId).orElseThrow(() -> new AppException("uset not found", HttpStatus.NOT_FOUND));

		Profile p = prepo.findByUserUserId(userId).orElse(null);
		ProfileDto pdto = mapper.map(p, ProfileDto.class);

//		UserDto dto=new UserDto();
//		dto.setEmail(existing.getEmail());
//		dto.setUserId(existing.getId());

		UserDto dto = mapper.map(user, UserDto.class);
		dto.setPdto(pdto);
		
		return dto;
	}

	@Override
	public List<UserDto> getAll() {
		List<User> users = urepo.findAll();

		List<UserDto> dtos = 
				users.
				stream()
				.map(user ->{
			
			Profile p= prepo.findByUserUserId(user.getUserId()).orElse(null);
			ProfileDto pdto = mapper.map(p, ProfileDto.class);
			
			UserDto udto = mapper.map(user, UserDto.class);
			udto.setPdto(pdto);
			return udto;	       

		}).toList();
		
		
//					UserDto dto = new UserDto();
//					
//					dto.setEmail(user.getEmail());
//					dto.setUserId(user.getId());
//					return dto;

		return dtos;
	}

	@Override
	public void deleteById(Integer userId) {
		urepo.deleteById(userId);

	}

	@Override
	public UserDto updateUser(Integer userId, UserUpdateRequest request) {

		User user = urepo.findById(userId).orElse(null);
		if (user == null) {
			throw new AppException("user not foundApp", HttpStatus.NOT_FOUND);
		}
//		existing.setEmail(request.getEmail());
//		existing.setPassword(request.getPassword());
//		existing =urepo.save(existing);
		user = mapper.map(request, User.class);
		user = urepo.save(user);

//		UserDto dto = new UserDto();
//		dto.setEmail(existing.getEmail());
//		dto.setUserId(existing.getId());

		UserDto dto = mapper.map(user, UserDto.class);
		return dto;
	}

}
