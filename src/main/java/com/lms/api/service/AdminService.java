package com.lms.api.service;

import java.util.List;

import com.lms.api.dtos.LoanTypeDto;
import com.lms.api.dtos.UserDto;

public interface AdminService {

	public String deleteUser(Long userId);

	public UserDto updateUser(UserDto userDto);

	public String changeLoanApplicationStatus(Long loanApplicationId, String status);

	public String viewAllLoanApplications();
	public List<UserDto> viewAllUsers();
	
	public LoanTypeDto addLoanType(LoanTypeDto loanTypeDto);
	public List<LoanTypeDto> viewAllLoanTypes();
    public LoanTypeDto updateLoanType(LoanTypeDto loanTypeDto);
    
    }
