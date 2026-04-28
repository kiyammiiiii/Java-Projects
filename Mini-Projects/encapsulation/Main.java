package encapsulation;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Scanner scan = new Scanner(System.in);
		 
		 String empID, firstName, lastName, initial;
		 double basic, incentive, rent, meal, pFund, taxes, loan;

	        Employee employee = new Employee();
	        
	        System.out.print("Enter Employee ID:");
	        empID = scan.nextLine();	        
	        employee.setEmpID(empID);
	       	      
	        System.out.print("Enter employee Last Name: ");
	        lastName = scan.nextLine();
	        employee.setLastName(lastName);
	        
	        System.out.print("Enter employee First Name: ");
	        firstName = scan.nextLine();
	        employee.setFirstName(firstName);
	        
	        System.out.print("Enter employee Middle Initial: ");
	        initial = scan.nextLine();
	        employee.setMiddleInitial(initial);
	        
	        System.out.println("-----------------------------------------------------------------------");

	        System.out.print("Enter basic pay: ");
	        basic = scan.nextDouble();
	        employee.setBasicPay(basic);

	        System.out.print("Enter incentive pay: ");
	        incentive = scan.nextDouble();
	        employee.setIncentivePay(incentive);

	        System.out.print("Enter house rent allowance: ");
	        rent = scan.nextDouble();
	        employee.setHouseRentAllowance(rent);

	        System.out.print("Enter Meal Allowance: ");
	        meal = scan.nextDouble();
	        employee.setMealAllowance(meal);
	        
	        System.out.println("-----------------------------------------------------------------------");

	        
	        System.out.print("Enter provident fund: ");
	        pFund = scan.nextDouble();
	        employee.setProvidentFund(pFund);

	        System.out.print("Enter professional tax: ");
	        taxes = scan.nextDouble();
	        employee.setProfessionalTax(taxes);

	        System.out.print("Enter loan: ");
	        loan = scan.nextDouble();
	        employee.setLoan(loan);
	        
	        System.out.println("-----------------------------------------------------------------------");
	        
	        System.out.println("----------------------------EMPLOYEE PAYSLIP---------------------------");
	        
	        System.out.println("-----------------------------------------------------------------------");

	        System.out.println("Employee ID: " + employee.getEmpID());
	        System.out.println("Employee Name: " + employee.getFirstName() + " " + employee.getMiddleInitial() + " "+ employee.getLastName());
	        
	        System.out.println("-----------------------------------------------------------------------");
	        System.out.println("EARNINGS");
	        System.out.println("-----------------------------------------------------------------------");
	        
	        System.out.println("Basic: \t\t" + employee.getBasicPay());
	        System.out.println("Incentive Pay: \t\t" + employee.getIncentivePay());
	        System.out.println("House Rent Allowance: \t\t" + employee.getHouseRentAllowance());
	        System.out.println("Meal Allowance: \t\t" + employee.getMealAllowance());

	        System.out.println("-----------------------------------------------------------------------");
	        System.out.println("DEDUCTIONS");
	        System.out.println("-----------------------------------------------------------------------");
	        
	        System.out.println("Provident Fund: \t\t" + employee.getProvidentFund());
	        System.out.println("Professional Tax: \t\t" + employee.getProfessionalTax());
	        System.out.println("Loan: \t\t" + employee.getLoan());
	        
	        System.out.println("-----------------------------------------------------------------------");
	        
	        System.out.println("Total earnings: \t\t" + employee.getTotalEarnings());
	        System.out.println("Total deduction: \t\t" + employee.getTotalDeduction());
	        System.out.println("Net pay: \t\t" + employee.getNetPay());

	}

}
