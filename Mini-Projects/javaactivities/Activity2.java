package javaactivities;
import java.util.Scanner;

public class Activity2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		String FamilyName="";
		int noOfMembers;
		double houseExpense, foodExpense, childExpense, transportExpense, hcExpense, others, annualCost, monthlyCost;
		
		System.out.print("Enter your Family Name: ");
		FamilyName=scan.nextLine();
		
		System.out.print("No. of members of the family: ");
		noOfMembers=scan.nextInt();
		
		System.out.print("Housing Expenses: ");
		houseExpense=scan.nextDouble();
		
		System.out.print("Food Expenses: ");
		foodExpense=scan.nextDouble();
		
		System.out.print("Child Care Expenses: ");
		childExpense=scan.nextDouble();
		
		System.out.print("Transportation Expenses: ");
		transportExpense=scan.nextDouble();
		
		System.out.print("Health Care Expenses: ");
		hcExpense=scan.nextDouble();
		
		System.out.print("Other Necessities Expenses: ");
		others=scan.nextDouble();
		
		monthlyCost= houseExpense + foodExpense + childExpense + transportExpense + hcExpense + others;
		annualCost= monthlyCost * 12;
		
		System.out.println();
		
		System.out.println("Monthly cost of " + FamilyName + " family with " + noOfMembers
							+ " members in the family");
		
		System.out.println();
		
		System.out.println("Monthly Total: " + monthlyCost);
		System.out.println("Annual Total: " + annualCost); 

	}

}
