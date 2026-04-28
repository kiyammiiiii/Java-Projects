package Inheritance;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		Scanner sc = new Scanner(System.in);
		
		String name, id, program;
		int yob, NoS;
		
		System.out.print("Enter Student Name:");
		name = scan.nextLine();
		
		System.out.print("Enter Birth Year:");
		yob = scan.nextInt();
									
		System.out.print("Enter ID Number:");
		id = sc.nextLine();
		
		System.out.print("Enter Program:");
		program = sc.nextLine();
		
		System.out.print("Enter No of. Student:");
		NoS = sc.nextInt();
		
		Student s = new Student (name,yob,id, program, NoS);
		
		System.out.println();
		
		s.printInfo();
		
	
		
		
		
	  
	       

	}

}
