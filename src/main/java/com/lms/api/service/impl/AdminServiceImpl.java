package com.lms.api.service.impl;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lms.api.dao.AdminDao;
import com.lms.api.dtos.LoanTypeDto;
import com.lms.api.dtos.RoleDto;
import com.lms.api.dtos.UserDto;
import com.lms.api.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

	@Autowired
	private AdminDao adminDao;
	
	@Override
	public UserDto addRole(@Valid RoleDto roleDto) {
		
		
		adminDao.addRole(roleDto);
		return null;
	}

	@Override
	public UserDto register(UserDto userDto) {
		
		return null;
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
