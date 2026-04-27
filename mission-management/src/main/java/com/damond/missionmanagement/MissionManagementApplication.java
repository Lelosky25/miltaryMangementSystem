package com.damond.missionmanagement;

import java.util.Scanner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MissionManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(MissionManagementApplication.class, args);

		Scanner scanner = new Scanner(System.in);
		boolean running = true;

		while (running) {
			System.out.println("\nWelcome to the Mission Management System");
			System.out.println("1. View");
			System.out.println("2. Units");
			System.out.println("3. Mission");
			System.out.println("4. Resources");
			System.out.println("5. Assign");
			System.out.println("6. Exit");
			System.out.print("Select an option: ");

			String input = scanner.nextLine().trim();
			int choice;
			try {
				choice = Integer.parseInt(input);
			} catch (NumberFormatException e) {
				System.out.println("  Invalid input. Please enter a number 1-6.");
				continue;
			}

			switch (choice) {
				case 1:
					System.out.println("  (View not yet implemented)");
					break;
				case 2:
					UnitMenu.MissionMenu();
					break;
				case 3:
					Missionasn.MissionMenuasn();
					break;
				case 4:
					resourceMenu.Resourcemain();
					break;
				case 5:
					System.out.println("  (Assign not yet implemented)");
					break;
				case 6:
					System.out.println("Exiting Mission Management System. Goodbye.");
					running = false;
					break;
				default:
					System.out.println("  Invalid option. Please enter 1-6.");
			}
		}

		scanner.close();
	}
}







