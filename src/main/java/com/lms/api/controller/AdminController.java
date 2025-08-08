package com.lms.api.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.api.dtos.RoleDto;
import com.lms.api.dtos.UserDto;
import com.lms.api.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private AdminService adminService;
	
	// User registration endpoint
	
	@PostMapping("/register-user")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	public ResponseEntity<UserDto> registerUser(@RequestBody @Valid UserDto userDto) {
		
		UserDto dbUserDto = adminService.register(userDto);
		return null;
	}
	
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	public ResponseEntity<UserDto> addRole(@RequestBody @Valid RoleDto roleDto) {
		
		UserDto dbUserDto = adminService.addRole(roleDto);
		return null;
	}

}
