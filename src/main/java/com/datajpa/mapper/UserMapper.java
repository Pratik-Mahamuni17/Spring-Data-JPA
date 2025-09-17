package com.datajpa.mapper;

import java.util.stream.Collectors;

import com.datajpa.dto.AddressDTO;
import com.datajpa.dto.UserDTO;
import com.datajpa.entities.Address;
import com.datajpa.entities.User;

public class UserMapper {

	public static UserDTO toDTO(User user) {
		UserDTO dto = new UserDTO();
		dto.setId(user.getId());
		dto.setFirstName(user.getFirstName());
		dto.setLastName(user.getLastName());
		dto.setEmail(user.getEmail());
		dto.setPhoneNumber(user.getPhoneNumber());

		if (user.getAddresses() != null) {
			dto.setAddresses(user.getAddresses().stream().map(UserMapper::toAddressDTO) // Address → AddressDTO
					.collect(Collectors.toList()));
		}

		return dto;

	}

	public static AddressDTO toAddressDTO(Address address) {

		AddressDTO dto = new AddressDTO();
		dto.setId(address.getId());
		dto.setCity(address.getCity());
		dto.setPincode(address.getPincode());
		dto.setUserId(address.getUser().getId());
		return dto;
	}

}
