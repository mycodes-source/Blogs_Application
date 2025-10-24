package com.sunbeam.service;

import com.sunbeam.dto.LoginRequest;
import com.sunbeam.entity.User;

public interface UserService {

	User register(User user);

	boolean login(LoginRequest loginRequest);

}
