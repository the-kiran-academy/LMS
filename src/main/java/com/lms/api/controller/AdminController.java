package com.lms.api.controller;

import javax.mail.MessagingException;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.api.dtos.RoleDto;
import com.lms.api.dtos.UserDto;
import com.lms.api.mail.MailService;
import com.lms.api.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private AdminService adminService;
	
	@Autowired
	private MailService mailService;

	// User registration endpoint

	@PostMapping("/register-user")
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	public ResponseEntity<UserDto> registerUser(@RequestBody @Valid UserDto userDto)  {

		UserDto dbUserDto = adminService.register(userDto);
		return new ResponseEntity<UserDto>(dbUserDto, HttpStatus.CREATED);
	}

	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@PostMapping("/create-role")
	public ResponseEntity<RoleDto> addRole(@RequestBody @Valid RoleDto roleDto) {

		RoleDto dbRoleDto = adminService.addRole(roleDto);
		return new ResponseEntity<RoleDto>(dbRoleDto, HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@GetMapping("/send-otp")
	public ResponseEntity<String> sendOtp() throws MessagingException {
		
		// genererate 4 digit otp
		String otp = String.valueOf((int) (Math.random() * 9000) + 1000);
		
		mailService.sendOtp("salikramchadar@gmail.com", "Your OTP", otp);
		return new ResponseEntity<String>(otp, HttpStatus.OK);
	}

}
