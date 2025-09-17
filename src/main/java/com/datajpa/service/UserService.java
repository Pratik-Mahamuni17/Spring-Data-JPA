package com.datajpa.service;

import java.util.List;

import org.springframework.stereotype.Service;


import com.datajpa.dto.UserDTO;
import com.datajpa.entities.User;
import com.datajpa.mapper.UserMapper;
import com.datajpa.reposatories.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository ;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public User saveUser(User user) {
		
		if (user.getAddresses() != null) {
	        user.getAddresses().forEach(address -> address.setUser(user));
	    }
		return userRepository.save(user);
	}
	
	public User updateUser(User user,int id) {
		User existingUser = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User Not Found" + id));
		existingUser.setFirstName(user.getFirstName());
		existingUser.setLastName(user.getLastName());
		existingUser.setPhoneNumber(user.getPhoneNumber());
		existingUser.setEmail(user.getEmail());
		
		if(user.getAddresses() != null) {
			existingUser.getAddresses().clear();
			user.getAddresses().forEach(address -> {
				address.setUser(existingUser);
				address.setPincode(address.getPincode());
				address.setCity(address.getCity());
				existingUser.getAddresses().add(address);
			});
		}
		return userRepository.save(existingUser);
	}
	
	public User getUserById(int id) {
		return userRepository.findById(id)
	              .orElseThrow(() -> new RuntimeException("User not found"));
		
	}
	
	public List<UserDTO> getAllUsers(String firstName) {
		
		List<User> users;
		
		if(firstName != null) {			
			users = userRepository.findByfirstName(firstName);
		}else {
			users = userRepository.findAll();
		}
		
		return users.stream()
					.map(UserMapper :: toDTO)
					.toList();
	}
}
