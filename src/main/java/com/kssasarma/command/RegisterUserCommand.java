package com.kssasarma.command;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import com.kssasarma.controllers.UserController;

@Component
public class RegisterUserCommand implements Command {

	private UserController userController;

	private RegisterUserCommand(UserController userController) {
		this.userController = userController;
	}

	@Override
	public boolean matches(String input) {
		List<String> inpWords = Arrays.stream(input.split(" ")).toList();
		if (inpWords.size() != 4 || !inpWords.get(0).equals(CommandKeywords.REGISTER_USER)) {
			return false;
		}
		return true;
	}

	@Override
	public void execute(String input) {
		List<String> inpWords = Arrays.stream(input.split(" ")).toList();
		String userName = inpWords.get(3);
		String phoneNumber = inpWords.get(2);
		String password = inpWords.get(1);

		System.out.println("Registering user with details:");
		System.out.println("Name: " + userName);
		System.out.println("Phone Number: " + phoneNumber);
		// Note: In a real application, never print passwords or sensitive information
		System.out.println("Password: " + password);
		// Add logic to register the user in the system

		// call user service to save user details

		userController.registerUser(new com.kssasarma.dto.RegisterUserRequestDto(userName, phoneNumber, password));

	}

}
