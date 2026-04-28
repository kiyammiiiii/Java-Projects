package javaactivities;
import java.util.Scanner;
public class ReviewActivity1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Scanner scan = new Scanner(System.in);
	
	int i;

	String[] IDnumber = {"2022-001","2022-002","2022-003","2022-004"};
	String[] Name = {"James Cooper","Princess Smith","Diana Ross","James Butler"};
	String[] Course = {"BSIT","BSCS","BSIS","BSEMC"};
	String[] Sports = {"Basketball","Badminton","Swimming","Baseball"};
	String[] Contact = {"0920864756","09178675454","09167657382","09108877635"};
	

	System.out.println("Student Name:" + Name[0] + "," + Name[1] + "," + Name[2] + "," + Name[3]); 
	System.out.print("Enter student Index:"); 
	i=scan.nextInt(); 
	
	System.out.println();

		System.out.println("Index Number    :" +  i);
		System.out.println("Student ID      :" + IDnumber[i]);
		System.out.println("Name of Student :" + Name[i]);
		System.out.println("Course          :" + Course[i]);
		System.out.println("Sports          :" + Sports[i]);
		System.out.println("Contact Number  :" + Contact[i]);

}
}
