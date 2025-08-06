package com.lms.api.exceptions;

import com.lms.api.constants.UserStatus;

public class UserSuspendedException extends RuntimeException {
	
	/**
	 * @author RAM
	 *
	 */
	private static final long serialVersionUID = 1L;

	public UserSuspendedException(String value) {
		super(value);
	}
	
	public UserSuspendedException(UserStatus status) {
		super(status.getStatus());
	}

}
