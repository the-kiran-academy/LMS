package com.lms.api.service;

import com.lms.api.dtos.LoanApplicationDto;
import com.lms.api.dtos.UserDto;

public interface UserService {
	
	public UserDto getUserById(Long userId);
	public UserDto getUserByEmail(String email);
	public UserDto updateUser(UserDto userDto);
	public String deleteUser(Long userId);
	public String changePassword(Long userId, String oldPassword, String newPassword);
	
	
	
	public LoanApplicationDto applyForLoan(LoanApplicationDto loanApplicationDto);
	public LoanApplicationDto getLoanApplicationById(Long loanApplicationId);
	public String checkLoanStatus(Long loanApplicationId);
	
	

}
