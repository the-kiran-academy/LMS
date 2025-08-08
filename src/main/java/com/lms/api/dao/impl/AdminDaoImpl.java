package com.lms.api.dao.impl;

import javax.validation.Valid;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.lms.api.dao.AdminDao;
import com.lms.api.dtos.RoleDto;
import com.lms.api.entity.UserEntity;

@Repository
public class AdminDaoImpl implements AdminDao {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public void register(UserEntity userEntity) {
		try (Session session = sessionFactory.openSession()) {
			session.save(userEntity);
			session.beginTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to register user");
		}
	}

	@Override
	public void addRole(@Valid RoleDto roleDto) {
		
		
	}

}
