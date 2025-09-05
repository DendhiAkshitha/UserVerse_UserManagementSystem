package com.js.usermanagement.service;

import java.util.List;

import com.js.usermanagement.dto.UserRequest;
import com.js.usermanagement.dto.UserResponse;

public interface UserService {
	UserResponse createUser(UserRequest request);
	UserResponse getUserById(Long id);
	List<UserResponse> getAllUsers();
	UserResponse updateUser(Long id, UserRequest request);
	void deleteUser(Long id);
	

}
