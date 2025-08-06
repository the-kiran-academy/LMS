package com.lms.api.constants;

public enum LoanApplicationStatus {

	PENDING("Pending"),
	APPROVED("Approved"),
	REJECTED("Rejected");
	private final String status;

	LoanApplicationStatus(String status) {
		this.status = status;
	}

	public String getStatus() {
		return status;
	}
}
