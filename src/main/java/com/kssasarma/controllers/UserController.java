package com.kssasarma.controllers;

import org.springframework.stereotype.Controller;

import com.kssasarma.dto.RegisterUserRequestDto;
import com.kssasarma.models.Users;
import com.kssasarma.services.UserService;

@Controller
public class UserController {

	UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	public Users registerUser(RegisterUserRequestDto requestDto) {
		return userService.registerUser(requestDto.getName(), requestDto.getPhoneNumber(), requestDto.getPassword());
	}

}
