package com.lms.api.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplicationDto {

	private long id;

	private long userId;

	private long loanTypeId;

	private double amount;

	private int tenure; // in months

	private String status;

}
