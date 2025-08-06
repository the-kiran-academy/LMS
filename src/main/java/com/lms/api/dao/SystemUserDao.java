package com.lms.api.dao;

import com.lms.api.security.CustomUserDetail;

public interface SystemUserDao {
	public CustomUserDetail loadUserByUserId(String userId);

	
}
