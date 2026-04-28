package finalproject;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class reservationSystem {
	
	 private ArrayList<reservation> reservations;

	    public reservationSystem() {
	        this.reservations = new ArrayList<>();
	    }
	    
	    
	    public void viewReservations() {
	        if (reservations.isEmpty()) {
	            System.out.println("No reservations found.\n");
	        } else {
	            System.out.println("Reservations:");
	            System.out.println("#  Date          Time      Name             Adults  Children");
	            for (int i = 0; i < reservations.size(); i++) {
	                reservation reservation = reservations.get(i);
	                System.out.printf("%-2d %-12s %-9s %-17s %-7d %-8d\n",
	                        (i + 1), reservation.getDate(), reservation.getTime(),
	                        reservation.getName(), reservation.getAdults(), reservation.getChildren());
	            }
	            System.out.println();
	        }
	    }
	    
	    public void makeReservation(Scanner scanner) {
	    	 System.out.println("Enter the following details:");
	    	    String name = getNonEmptyInput(scanner, "Name: ");
	    	    String date = getNonEmptyInput(scanner, "Date (e.g., Nov 10, 2020): ");
	    	    String time = getNonEmptyInput(scanner, "Time (e.g., 10:00 am): ");
	        int adults = getIntInput(scanner, "No of Adults: ");
	        int children = getIntInput(scanner, "No of Children: ");

	        reservations.add(new reservation(name, date, time, adults, children));
	        System.out.println("Reservation added successfully!\n");
	    }

	    public void deleteReservation(Scanner scanner) {
	    	
	    	if (reservations.isEmpty()) {
	            System.out.println("No reservations found.\n");
	        } else {
	            System.out.println("Reservations:");
	            System.out.println("#  Date          Time      Name             Adults  Children");
	            for (int i = 0; i < reservations.size(); i++) {
	                reservation reservation = reservations.get(i);
	                System.out.printf("%-2d %-12s %-9s %-17s %-7d %-8d\n",
	                        (i + 1), reservation.getDate(), reservation.getTime(),
	                        reservation.getName(), reservation.getAdults(), reservation.getChildren());
	            }
	            
		        int reservationNumber = getIntInput(scanner,"Enter the reservation number to delete:");

		        if (reservationNumber >= 1 && reservationNumber <= reservations.size()) {
		            reservations.remove(reservationNumber - 1);
		            System.out.println("Reservation deleted successfully!\n");
		        } else {
		            System.out.println("Invalid reservation number.\n");
		            deleteReservation(scanner);
		        }
	        }
	    	
	    	System.out.println();
	    }

	    public void generateReport() {
	        if (reservations.isEmpty()) {
	            System.out.println("No reservations found.\n");
	        } else {
	            System.out.println("Report:");
	            System.out.println("#  Date          Time      Name             Adults  Children  Subtotal");
	            double grandTotal = 0.0;
	            for (int i = 0; i < reservations.size(); i++) {
	                reservation reservation = reservations.get(i);
	                double subtotal = reservation.getSubtotal();
	                grandTotal += subtotal;
	                System.out.printf("%-2d %-12s %-9s %-17s %-7d %-9d $%.2f\n",
	                        (i + 1), reservation.getDate(), reservation.getTime(),
	                        reservation.getName(), reservation.getAdults(), reservation.getChildren(), subtotal);
	            }
	            System.out.println();
	            System.out.println("Total number of Adults: " + getTotalAdults());
	            System.out.println("Total number of Kids: " + getTotalChildren());
	            System.out.println("Grand Total: PHP " + grandTotal);
	            System.out.println();
	        }
	    }
	    
	    public int getTotalAdults() {
	        int totalAdults = 0;
	        for (reservation reservation : reservations) {
	            totalAdults += reservation.getAdults();
	        }
	        return totalAdults;
	    }

	    public int getTotalChildren() {
	        int totalChildren = 0;
	        for (reservation reservation : reservations) {
	            totalChildren += reservation.getChildren();
	        }
	        return totalChildren;
	    }

	    private int getIntInput(Scanner scanner, String message) {
	        while (true) {
	            System.out.print(message);
	            String input = scanner.nextLine().trim();

	            if (input.isEmpty()) {
	                System.out.println("Field cannot be empty!\n");
	                continue;
	            }

	            try {
	                int number = Integer.parseInt(input);
	                return number;
	            } catch (NumberFormatException e) {
	                System.out.println("Invalid input. Please enter a valid integer.\n");
	            }
	        }
	    }

	    
	    private String getNonEmptyInput(Scanner scanner, String prompt) {
	        String input;
	        do {
	            System.out.print(prompt);
	            input = scanner.nextLine().trim();
	            if (input.isEmpty()) {
	                System.out.println("Field cannot be empty!\n");
	            }
	        } while (input.isEmpty());
	        return input;
	    }

}
