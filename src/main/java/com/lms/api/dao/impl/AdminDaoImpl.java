package com.lms.api.dao.impl;

import javax.persistence.PersistenceException;
import javax.validation.Valid;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.lms.api.dao.AdminDao;
import com.lms.api.entity.RolesEntity;
import com.lms.api.entity.UserEntity;
import com.lms.api.exceptions.ResourceAlreadyExistsException;

@Repository
public class AdminDaoImpl implements AdminDao {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public void register(UserEntity userEntity)  {
		
		
		
		try (Session session = sessionFactory.openSession()) {
			
			UserEntity dbUser = getUserByUsernameOrEmail(userEntity.getUsername(), userEntity.getEmail());
			if (dbUser == null) {
				session.save(userEntity);
				session.beginTransaction().commit();
			}else {
				throw new ResourceAlreadyExistsException("User already exists with username or email");
			}
		} 
		catch (ResourceAlreadyExistsException e) {
			throw new ResourceAlreadyExistsException("User already exists with username: " + userEntity.getUsername());
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to register user");
		}
	}

	@Override
	public void addRole(@Valid RolesEntity roleeEntity) {

		try (Session session = sessionFactory.openSession()) {

			session.save(roleeEntity);
			session.beginTransaction().commit();

		} 
		
		catch (ConstraintViolationException e) {
			throw new ResourceAlreadyExistsException("Role already exists: " + roleeEntity.getRoleName());
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public UserEntity getUserByUsernameOrEmail(String username, String email) {
		try (Session session = sessionFactory.openSession()) {
			
			String hql = "FROM UserEntity WHERE username = :username OR email = :email";
			UserEntity userEntity = session.createQuery(hql, UserEntity.class).setParameter("username", username)
					.setParameter("email", email).uniqueResult();
			if (userEntity != null) {
				return userEntity;
			}
			return null;
		} catch (PersistenceException e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to retrieve user by username or email");
		}
	}
	
	

}
