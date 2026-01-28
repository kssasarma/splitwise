package com.kssasarma.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RegisterUserRequestDto {
	private String name;
	private String phoneNumber;
	private String password;
}
