package com.lms.api.dao.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import com.lms.api.dao.SystemUserDao;
import com.lms.api.entity.UserEntity;
import com.lms.api.security.CustomUserDetail;

/**
 * @author RAM
 *
 */
@Repository
public class SystemUserDaoImpl implements SystemUserDao {
	private static Logger log = LogManager.getLogger(SystemUserDaoImpl.class);

	@Autowired
	private SessionFactory factory;

	@Autowired
	public PasswordEncoder passwordEncoder;

	@Override
	public CustomUserDetail loadUserByUserId(String username) {

		CustomUserDetail customerUserDetail = null;
		UserEntity userEntity = null;
		try (var session = factory.openSession()) {
			session.setDefaultReadOnly(false);
			
			userEntity = session.get(UserEntity.class, username);
			
			System.out.println("UserEntity = " + userEntity);
			
			if (userEntity != null) {
				customerUserDetail = new CustomUserDetail();
				customerUserDetail.setId(userEntity.getUsername());
				customerUserDetail.setUsername(username);
				customerUserDetail.setPassword(userEntity.getPassword());
				customerUserDetail.setRoles(userEntity.getRole());
				customerUserDetail.setStatus(userEntity.getStatus().getStatus());
			}
			log.info("Loaded User ={}", username);
		} catch (Exception e) {
			log.error("Exception = {}", e.getMessage());
			e.printStackTrace();
		}
		return customerUserDetail;
	}

	
}
