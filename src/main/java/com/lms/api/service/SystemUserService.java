package com.lms.api.service;

import com.lms.api.security.CustomUserDetail;

public interface SystemUserService {
	public abstract CustomUserDetail loadUserByUserId(String userId);

	

}
