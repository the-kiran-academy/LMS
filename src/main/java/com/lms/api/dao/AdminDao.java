package com.lms.api.dao;

import javax.validation.Valid;

import com.lms.api.dtos.RoleDto;
import com.lms.api.entity.UserEntity;

public interface AdminDao {
	public void register(UserEntity	userEntity);

	public void addRole(@Valid RoleDto roleDto);

}
