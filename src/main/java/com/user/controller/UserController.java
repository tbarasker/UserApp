package com.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.dto.UserDto;
import com.user.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	/**
	 * API to store user data.
	 * @param userDto
	 * @return ResponseEntity
	 */
	@PostMapping("/users")
	public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto){
		UserDto savedUser = userService.createUser(userDto);
		return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
	}
	
	@GetMapping("/getallusers")
	public ResponseEntity<List<UserDto>> getAllUsers(){
		List<UserDto> users = userService.getAllUsers();
		return new ResponseEntity<>(users, HttpStatus.OK);
	}
	
	@GetMapping("/getuser/{id}")
	public ResponseEntity<UserDto> getUserById(@PathVariable("id") Long userid){
		UserDto user = userService.getUserById(userid);
		return new ResponseEntity<>(user, HttpStatus.OK);
	}
	
	@PutMapping("/updateduser/{id}")
	public ResponseEntity<UserDto> updateUser(@PathVariable("id") Long userid, @RequestBody UserDto userDto){
		userDto.setId(userid);
		UserDto updateUser = userService.updateUser(userDto);
		return new ResponseEntity<>(updateUser, HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteuser/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable("id") Long userid){
		userService.deleteUser(userid);
		return new ResponseEntity<>("User successfully deleted !!", HttpStatus.OK);
		
	}

}
