package com.kssasarma.command;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class CommandRegistry {

	private List<Command> commands;

	public CommandRegistry(RegisterUserCommand registerUserCommand) {
		this.commands = new ArrayList<>();
		commands.add(registerUserCommand);
	}

	public void execute(String input) {
		for (Command command : commands) {
			if (command.matches(input)) {
				command.execute(input);
				return;
			}
		}
		System.out.println("Unknown command: " + input);
	}

}
