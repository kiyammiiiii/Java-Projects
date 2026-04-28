package javaactivities;
import java.util.Scanner;

public class ReviewActivity3 {

		
		   public static void main(String[] args) {
			   
			   Scanner sc = new Scanner(System.in);
		        String[][] arr = new String[100][4];
		        String id, name, college, program;
		        String choice = "yes";
		        int row = 0;
            
		        while (choice.equals("yes")) {

		        	   do {
		                   System.out.print("Enter Student ID Number: ");
		                   id = sc.nextLine();
		                   if (id.isEmpty()) {
		                       System.out.println("ID Number cannot be blank.");
		                   }
		               } while (id.isEmpty());

		        	   System.out.println();
		        	   
		               do {
		                   System.out.print("Enter Student Full Name: ");
		                   name = sc.nextLine();
		                   if (name.isEmpty()) {
		                       System.out.println("Name cannot be blank.");
		                   }
		               } while (name.isEmpty());
		               
		               System.out.println();

		               do {
		                   System.out.print("Enter Student College: ");
		                   college = sc.nextLine();
		                   if (college.isEmpty()) {
		                       System.out.println("College cannot be blank.");
		                   }
		               } while (college.isEmpty());
		               
		               System.out.println();

		               do {
		                   System.out.print("Enter Student Program: ");
		                   program = sc.nextLine();
		                   if (program.isEmpty()) {
		                       System.out.println("Program cannot be blank.");
		                   }
		               } while (program.isEmpty());
		               
		               System.out.println();

		               arr[row][0] = id.toUpperCase();
		               arr[row][1] = name.toUpperCase();
		               arr[row][2] = college.toUpperCase();
		               arr[row][3] = program.toUpperCase();
		               row++;
		               
		               System.out.println("Record Successfully Saved");
		               
		               if (row == 100) {
		                   break;
		                }

		               do {
		                   System.out.print("Do you want to add more students? (yes/no): ");
		                   choice = sc.nextLine().toLowerCase();
		                   if (!choice.equalsIgnoreCase("yes") && !choice.equalsIgnoreCase("no")) {
		                	   System.out.println();
		                       System.out.println("Invalid input. Please enter 'yes' or 'no'.");
		                   }
		               } while (!choice.equalsIgnoreCase("yes") && !choice.equalsIgnoreCase("no"));
		           }
		        

		        System.out.println();

		        System.out.println("LIST OF STUDENT PARTICIPANTS");
		        
		        System.out.println();
		        
		        System.out.println("ID NUMBER \t\t STUDENT NAME \t\t\t COLLEGE  \t PROGRAM");
		        
		        
		        for(int i = 0; i<row;i++) {
		        	for(int a=0; a<4;a++) {
		        		 System.out.print(arr[i][a] + " \t\t ");
		        	}
		        	
		        	System.out.println();
		        }
		    }
		   }










