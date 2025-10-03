package com.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.user.dto.UserDto;
import com.user.service.UserService;

@SpringBootTest
class UserAppApplicationTests {
	
	@Autowired
	private UserService userService;

	@Test
	void contextLoads() {
	}
	
	@Test
	public void testCreateUser() {
		UserDto userDto = new UserDto();
		userDto.setId((long) 10);
		userDto.setFirstname("Ayush");
		userDto.setLastname("Chadokar");
		userDto.setEmail("ayush@gmail.com");
		
		UserDto response = userService.createUser(userDto);
		assertEquals(10, userDto.getId());
		assertNotNull(response);
	}
	
	@Test
	public void testGetAllUsers() {
		List<UserDto> response = userService.getAllUsers();
		assertNotNull(response);
	}
	
	@Test
	public void testGetUserByid() {
		UserDto response = userService.getUserById((long) 5);
		assertNotNull(response);
	}
	
	@Test
	public void testUpdateUser() {
		UserDto response = userService.getUserById((long) 5);
		assertNotNull(response);
		
		response.setFirstname("ABCD");
		response.setLastname("XYZ");
		
		UserDto result = userService.updateUser(response);
		assertEquals("ABCD", result.getFirstname());
		assertEquals("XYZ", result.getLastname());
	}
	
//	@Test
//	public void testDeleteUser() {
//		UserDto response = userService.getUserById((long) 2);
//		assertNotNull(response);
//		
//		userService.deleteUser((long) 9);
//		assertNull(response);
//	}
}
