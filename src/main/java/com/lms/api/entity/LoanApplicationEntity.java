package com.lms.api.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.lms.api.constants.LoanApplicationStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "loan_application")

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplicationEntity {
	// id, userId, loanTypeId, amount, tenure, status (PENDING/APPROVED/REJECTED)

	@Id
	private Long id;

	@ManyToOne
	private UserEntity userId;

	@OneToOne
	private LoanTypeEntity loanTypeId;

	@Column(nullable = false)
	private double amount;

	@Column(nullable = false)
	private int tenure; // in months

	@Column(nullable = false)
	private LoanApplicationStatus status; // PENDING, APPROVED, REJECTED

}
