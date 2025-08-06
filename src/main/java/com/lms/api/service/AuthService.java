package com.lms.api.service;

import com.lms.api.dtos.LoginResponseDto;
import com.lms.api.dtos.UserDto;

public interface AuthService {

	public LoginResponseDto login(String username, String password);
	public String register(UserDto userDto);
	

		
	
}
