package javaactivities;
import java.util.Scanner;
import java.util.ArrayList;
import java.text.DecimalFormat;

public class JavaMethods {
	static String name, remarks;
	static double average;
	static ArrayList<Double> gradeList = new ArrayList<Double>();
	static DecimalFormat decimalFormat = new DecimalFormat("#.##");

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double math, science, history, english, pe;
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter student name: ");
		name=scan.nextLine().toUpperCase();
		
		System.out.print("Enter student grade in English: ");
		english=scan.nextDouble();
		gradeList.add(english);
		
		System.out.print("Enter student grade in Math: ");
		math=scan.nextDouble();
		gradeList.add(math);
		
		System.out.print("Enter student grade in Science: ");
		science=scan.nextDouble();
		gradeList.add(science);
		
		System.out.print("Enter student grade in History: ");
		history=scan.nextDouble();
		gradeList.add(history);
		
		System.out.print("Enter student grade in PE: ");
		pe=scan.nextDouble();
		gradeList.add(pe);
		
		
		System.out.println();
		
		studentName(name);
		computedAverage(gradeList);
		studentRemarks(average);
		passOrfail(gradeList);
	}

	public static void studentName(String name) {
		System.out.println("Name of the student: " + name);
	}
	
	public static void computedAverage(ArrayList<Double> gradeList) {
		
		double total=0;
		
		 for(int i=0; i< gradeList.size(); i++) {
			 
			 total = total + gradeList.get(i);
			 
		 }
		
		 average = total/5;
		 
	System.out.println("Computed Average: " + decimalFormat.format(average) );
	}
	
	public static void studentRemarks(double average) {
		if(average >= 95 && average <=100 ) {
			System.out.println("Average Remarks: Excellent" );
		}
		
		if(average >= 90 && average <= 94 ) {
			System.out.println("Average Remarks: Very Good" );
		}
		
		if(average >= 85 && average <= 89 ) {
			System.out.println("Average Remarks: Good" );
		}
		
		if(average >= 75 && average <= 84 ) {
			System.out.println("Average Remarks: Passed" );
		}
		
		if(average <= 75 ) {
			System.out.println("Average Remarks: Failed" );
		}
	}
	
	public static void passOrfail(ArrayList<Double> gradeList) {
		int p =0 , f=0 ;
		
		for(int i=0; i< gradeList.size(); i++) {
		if(gradeList.get(i) >= 75) {
			p++;
		}
		else {
			f++;
		}
		
		}
		
		System.out.println("Number of Passed " + p + " Number of Failed " + f);
	}
}
