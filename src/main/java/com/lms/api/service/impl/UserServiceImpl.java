package com.lms.api.service.impl;

import com.lms.api.dtos.LoanApplicationDto;
import com.lms.api.dtos.UserDto;
import com.lms.api.service.UserService;

public class UserServiceImpl implements UserService {

	@Override
	public UserDto getUserById(Long userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDto getUserByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDto updateUser(UserDto userDto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String deleteUser(Long userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String changePassword(Long userId, String oldPassword, String newPassword) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public LoanApplicationDto applyForLoan(LoanApplicationDto loanApplicationDto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public LoanApplicationDto getLoanApplicationById(Long loanApplicationId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String checkLoanStatus(Long loanApplicationId) {
		// TODO Auto-generated method stub
		return null;
	}

}
