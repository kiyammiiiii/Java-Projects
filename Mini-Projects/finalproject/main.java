package finalproject;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		reservationSystem reservationSystem = new reservationSystem();
		

		while (true) {
		    System.out.println("RESTAURANT RESERVATION SYSTEM");
		    System.out.println("-----------------------------");
		    System.out.println("1. VIEW RESERVATIONS");
		    System.out.println("2. MAKE RESERVATION");
		    System.out.println("3. DELETE RESERVATION");
		    System.out.println("4. GENERATE REPORT");
		    System.out.println("5. EXIT");
		    System.out.print("Enter your choice: ");

		    String input = scanner.nextLine().trim();

		    if (input.isEmpty()) {
		        System.out.println("Empty input. Please enter a valid option.\n");
		        continue;
		    }

		    try {
		        int choice = Integer.parseInt(input);

		        switch (choice) {
		            case 1:
		                reservationSystem.viewReservations();
		                break;
		            case 2:
		                reservationSystem.makeReservation(scanner);
		                break;
		            case 3:
		                reservationSystem.deleteReservation(scanner);
		                break;
		            case 4:
		                reservationSystem.generateReport();
		                break;
		            case 5:
		                System.out.println("Thank you!");
		                System.exit(0);
		            default:
		                System.out.println("Invalid choice. Please enter a valid option.\n");
		        }
		    } catch (NumberFormatException e) {
		        System.out.println("Invalid input. Please enter a valid option.\n");
		    }
		}

		}

}
