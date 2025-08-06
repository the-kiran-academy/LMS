package com.lms.api.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.api.constants.UserStatus;
import com.lms.api.dao.SystemUserDao;
import com.lms.api.exceptions.UserDeactivatedException;
import com.lms.api.exceptions.UserSuspendedException;
import com.lms.api.security.CustomUserDetail;
import com.lms.api.service.SystemUserService;

/**
 * @author RAM
 *
 */
@Service
@Transactional(readOnly = true)
public class SystemUserServiceImpl implements SystemUserService {

	@Autowired
	public BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private SystemUserDao dao;

	@Override
	public CustomUserDetail loadUserByUserId(String userId) {
		var customUserDetail = dao.loadUserByUserId(userId);

		if (customUserDetail != null) {

			String status = customUserDetail.getStatus();

			if (UserStatus.INACTIVE.getStatus().equalsIgnoreCase(status)) {
				throw new UserDeactivatedException(UserStatus.INACTIVE);

			}
			if (UserStatus.SUSPENDED.getStatus().equalsIgnoreCase(status)) {
				throw new UserSuspendedException(UserStatus.SUSPENDED);
			}
		}

		return customUserDetail;

	}

}
