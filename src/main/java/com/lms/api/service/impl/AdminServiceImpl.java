package com.lms.api.service.impl;

import java.util.List;

import javax.validation.Valid;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.lms.api.dao.AdminDao;
import com.lms.api.dtos.LoanTypeDto;
import com.lms.api.dtos.RoleDto;
import com.lms.api.dtos.UserDto;
import com.lms.api.entity.RolesEntity;
import com.lms.api.entity.UserEntity;
import com.lms.api.mail.MailService;
import com.lms.api.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

	@Autowired
	private AdminDao adminDao;

	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private MailService mailService;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public RoleDto addRole(@Valid RoleDto roleDto) {

		RolesEntity roleEntity = mapper.map(roleDto, RolesEntity.class);

		adminDao.addRole(roleEntity);
		return roleDto;
	}

	@Override
	public UserDto register(UserDto userDto)  {
		
		// Bcrypt Password
		String endocedPassword = passwordEncoder.encode(userDto.getPassword());
        userDto.setPassword(endocedPassword);
        
		// Convert UserDto to UserEntity
		UserEntity userEntity = mapper.map(userDto, UserEntity.class);
		adminDao.register(userEntity);
		
		// mail sending
		mailService.sendText(userDto.getEmail(), "Registration Successfully Completed !",
				"Dear " + userDto.getName() + ",\n\n"
						+ "Your registration is successful. Welcome to our Loan Management System!\n\n"
						+ "Best regards,\nLoan Management System Team");
		
		
		return userDto;
	}

	@Override
	public String deleteUser(Long userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDto updateUser(UserDto userDto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String changeLoanApplicationStatus(Long loanApplicationId, String status) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String viewAllLoanApplications() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserDto> viewAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public LoanTypeDto addLoanType(LoanTypeDto loanTypeDto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<LoanTypeDto> viewAllLoanTypes() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public LoanTypeDto updateLoanType(LoanTypeDto loanTypeDto) {
		// TODO Auto-generated method stub
		return null;
	}

}
