package com.lms.api.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanTypeDto {

	private int id;

	private String name;

	private double interestRate;

	private String description;

}
