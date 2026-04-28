package ConstructorActivity;
import java.util.Scanner;

public class GovernmentID {
	String sss, tin, pagibig, philhealth;
	
	GovernmentID(){
		Scanner scanner = new Scanner(System.in);
		System.out.print("SSS#: ");
        this.sss = scanner.nextLine();
        System.out.print("TIN#: ");
        this.tin = scanner.nextLine();
        System.out.print("Pag-ibig#: ");
        this.pagibig = scanner.nextLine();
        System.out.print("PHILHEALTH#: ");
        this.philhealth = scanner.nextLine();
		
	}
	
	public void printGovernmentID() {
		
		System.out.println("SSS#: " + this.sss);
		System.out.println("TIN#: " + this.tin);
		System.out.println("Pag-ibig#: " + this.pagibig);
		System.out.println("PHILHEALTH#: " + this.philhealth);		
		
	}

}
