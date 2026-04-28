package ConstructorActivity;
import java.util.Scanner;

public class PersonalData {
	String firstname, lastname, middlename,birthdate,birthplace,religion,gender,status;
	int age;
	
	PersonalData(){
		Scanner scanner = new Scanner(System.in);
		 	System.out.print("Enter your Last name: ");
	        this.lastname = scanner.nextLine();
	        System.out.print("Enter your First name: ");
	        this.firstname = scanner.nextLine();
	        System.out.print("M.I: ");
	        this.middlename = scanner.nextLine();
	        System.out.print("Age: ");
	        this.age = scanner.nextInt();
	        System.out.print("Gender: ");
	        scanner.nextLine(); // consume the newline character
	        this.gender = scanner.nextLine();
	        System.out.print("Date of Birth: ");
	        this.birthdate = scanner.nextLine();
	        System.out.print("Place of Birth: ");
	        this.birthplace = scanner.nextLine();
	        System.out.print("Religion: ");
	        this.religion = scanner.nextLine();
	        System.out.print("Civil Status: ");
	        this.status = scanner.nextLine();
	        		
		
	}
	
	public void printPersonalData() {
        System.out.println("Name: " + this.firstname + " " + this.middlename + " " + this.lastname);
        System.out.println("Age: " + this.age);
        System.out.println("Gender: " + this.gender);
        System.out.println("Date of Birth: " + this.birthdate);
        System.out.println("Place of Birth: " + this.birthplace);
        System.out.println("Religion: " + this.religion);
        System.out.println("Civil Status: " + this.status);
    }

}
