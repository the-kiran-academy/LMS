package com.lms.api.exceptions;

import com.lms.api.constants.UserStatus;

public class UserDeactivatedException extends RuntimeException {
	
	/**
	 * @author RAM
	 *
	 */
	private static final long serialVersionUID = 1L;

	public UserDeactivatedException(String value) {
		super(value);
	}
	
	public UserDeactivatedException(UserStatus status) {
		super(status.getStatus());
	}

}
