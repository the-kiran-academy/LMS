package com.lms.api.constants;

public enum UserStatus {
	ACTIVE("Active"), 
	INACTIVE("Inactive"),
	SUSPENDED("Suspended");

	private final String status;

	UserStatus(String status) {
		this.status = status;
	}

	public String getStatus() {
		return status;
	}

}
