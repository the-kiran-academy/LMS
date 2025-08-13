package com.lms.api.constants;

public enum UserStatus {
	ACTIVE("ACTIVE"), 
	INACTIVE("INACTIVE"),
	SUSPENDED("SUSPENDED");

	private final String status;

	UserStatus(String status) {
		this.status = status;
	}

	public String getStatus() {
		return status;
	}

}
