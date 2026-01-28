package com.kssasarma.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.kssasarma.enums.UserStatus;
import com.kssasarma.models.Users;
import com.kssasarma.repositories.UserRepository;

@Service
public class UserService {

	UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public Users registerUser(String name, String phoneNumber, String password) {
		Optional<Users> userOptional = userRepository.findByPhoneNumber(phoneNumber);

		if (userOptional.isPresent()) {
			// We have a active user with the same phone number
			// Throw IllegalArgumentException
			if (userOptional.get().getStatus().equals(UserStatus.ACTIVE)) {
				throw new IllegalArgumentException("User with phone number " + phoneNumber + " already exists.");
			} else {
				// Reactivate the user
				Users existingUser = userOptional.get();
				existingUser.setName(name);
				existingUser.setPassword(password);
				existingUser.setStatus(UserStatus.ACTIVE);
				return userRepository.save(existingUser);
			}
		}
		// Fresh User
		Users user = new Users(name, phoneNumber, password, null, UserStatus.ACTIVE);
		return userRepository.save(user);
	}

}
