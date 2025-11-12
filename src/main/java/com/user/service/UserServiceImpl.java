package com.user.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.dto.UserDto;
import com.user.entities.User;
import com.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	/**
	 * Code to create user data.
	 */
	@Override
	public UserDto createUser(UserDto userDto) {
		//convert UserDto into User entity
//		User user = UserMapper.mapToUser(userDto);
		User user = modelMapper.map(userDto, User.class);
		User savedUser = userRepository.save(user);
		
		//convert User entity to UserDto
//		UserDto savedUserDto = UserMapper.mapToUserDto(savedUser);
		UserDto savedUserDto = modelMapper.map(savedUser, UserDto.class);
		return savedUserDto;
	}

	@Override
	public List<UserDto> getAllUsers() {
//		List<User> users = userRepository.findAll();
//		return users.stream().map(UserMapper::mapToUserDto).collect(Collectors.toList());
		return userRepository.findAll().stream().map(users -> modelMapper.map(users, UserDto.class)).collect(Collectors.toList());
	}

	@Override
	public UserDto getUserById(Long userid) {
		Optional<User> optionalUser = userRepository.findById(userid);
		User user = optionalUser.get();
		//convert entity to dto
//		UserDto userDto = UserMapper.mapToUserDto(user);
		UserDto userDto = modelMapper.map(user, UserDto.class);
		return userDto;
	}

	@Override
	public UserDto updateUser(UserDto userDto) {
		Optional<User> optional = userRepository.findById(userDto.getId());
		User existingUser = optional.get();
		existingUser.setFirstname(userDto.getFirstname());
		existingUser.setLastname(userDto.getLastname());
		existingUser.setEmail(userDto.getEmail());
		
		User updatedUser = userRepository.save(existingUser);
		//convert entity to dto
//		UserDto updatedUserDto = UserMapper.mapToUserDto(updatedUser);
		UserDto updatedUserDto = modelMapper.map(updatedUser, UserDto.class);
		return updatedUserDto;
	}

	@Override
	public void deleteUser(Long userid) {
		userRepository.deleteById(userid);
		
	}

}
