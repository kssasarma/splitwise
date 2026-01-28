package com.kssasarma.command;

public class ProfileCommand implements Command {

	@Override
	public boolean matches(String input) {
		return input.equalsIgnoreCase("updateProfile");
	}

	@Override
	public void execute(String input) {
		System.out.println("Displaying user profile...");
		// Add logic to display user profile details
	}

}
