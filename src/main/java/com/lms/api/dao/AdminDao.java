package com.lms.api.dao;

import javax.validation.Valid;

import com.lms.api.dtos.RoleDto;
import com.lms.api.entity.RolesEntity;
import com.lms.api.entity.UserEntity;

public interface AdminDao {
	public void register(UserEntity	userEntity);
	
	public UserEntity getUserByUsernameOrEmail(String username,String email);

	public void addRole(@Valid RolesEntity roleDto);

}
