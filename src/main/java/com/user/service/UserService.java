package com.user.service;

import java.util.List;

import com.user.dto.UserDto;

public interface UserService {

	UserDto createUser(UserDto userDto);

	List<UserDto> getAllUsers();

	UserDto getUserById(Long userid);

	UserDto updateUser(UserDto userDto);

	void deleteUser(Long userid);

}
