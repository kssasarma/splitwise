package com.kssasarma;

import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.kssasarma.command.CommandRegistry;

@SpringBootApplication
public class SplitwiseApplication implements CommandLineRunner {
	Scanner scanner = new Scanner(System.in);
	CommandRegistry commandRegistry;

	public static void main(String[] args) {
		SpringApplication.run(SplitwiseApplication.class, args);
	}

	public SplitwiseApplication(CommandRegistry commandRegistry) {
		this.commandRegistry = commandRegistry;
	}

	@Override
	public void run(String... args) throws Exception {
		while (true) {
			System.out.println("Cheppandi em cheddam? (Type 'exit' to quit)");
			System.out.print("Enter command: ");
			commandRegistry.execute(scanner.nextLine());
		}
	}

}
