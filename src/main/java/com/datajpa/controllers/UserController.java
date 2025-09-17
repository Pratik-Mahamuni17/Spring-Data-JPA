package com.datajpa.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.datajpa.dto.UserDTO;
import com.datajpa.entities.User;
import com.datajpa.mapper.UserMapper;
import com.datajpa.service.UserService;

@RestController
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/createuser")
	public ResponseEntity<String> createUser(@RequestBody User user) {
		userService.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED)
							 .body("User is Created...");
	}
	
	@PutMapping("/updateuser/{id}")
	public ResponseEntity<UserDTO> updateUser(@RequestBody User user, @PathVariable int id) {
		User updatedUser = userService.updateUser(user, id);
		return ResponseEntity.ok(UserMapper.toDTO(updatedUser));
	}
	
	@GetMapping("/getuser/{id}")
	public ResponseEntity<UserDTO> getUserById(@PathVariable int id) {
		
		return ResponseEntity.ok(UserMapper.toDTO(userService.getUserById(id)));
	}
	
	@GetMapping("/getall")
	public ResponseEntity<List<UserDTO>> getAllUsers(@RequestParam String firstName) {
		
		return ResponseEntity.ok(userService.getAllUsers(firstName));
		
	}

}
