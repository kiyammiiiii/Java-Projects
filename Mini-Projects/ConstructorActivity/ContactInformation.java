package ConstructorActivity;
import java.util.Scanner;

public class ContactInformation {
	
	String barangay ,municipality, province, email, pNumber; 
	
	ContactInformation(){
		Scanner scanner = new Scanner(System.in);
		System.out.print("Street/Barangay: ");
        this.barangay = scanner.nextLine();
        System.out.print("City/Municipality: ");
        this.municipality = scanner.nextLine();
        System.out.print("Province: ");
        this.province = scanner.nextLine();
        System.out.print("Email Address: ");
        this.email = scanner.nextLine();
        System.out.print("Phone Number: ");
        this.pNumber = scanner.nextLine();
        
		
	}
	
	public void printConactInformation() {
		
		System.out.println("Street/Barangay: " + this.barangay);
		System.out.println("City/Municipality: " + this.municipality);
		System.out.println("Province: " + this.province);
		System.out.println("Email Address: " + this.email);
		System.out.println("Phone Number: " + this.pNumber);
		
	}

}
