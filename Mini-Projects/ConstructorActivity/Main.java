package ConstructorActivity;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("---------------------------------------------------------");
		System.out.println("EMPLOYEE'S DATA ENTRY");
		System.out.println("---------------------------------------------------------");
		
		PersonalData pd = new PersonalData();
		
		System.out.println();
		
		ContactInformation ci = new ContactInformation();
		
		System.out.println();
		
		GovernmentID  gi = new GovernmentID();
		
		System.out.println();
		
		System.out.println("---------------------------------------------------------");
		System.out.println("PERSONAL DATA");
		System.out.println("---------------------------------------------------------");
		
		pd.printPersonalData();
		
		System.out.println("---------------------------------------------------------");
		System.out.println("CONTACT INFORMATION");
		System.out.println("---------------------------------------------------------");
		
		ci.printConactInformation();
		
		System.out.println("---------------------------------------------------------");
		System.out.println("GOVERNMENT ID");
		System.out.println("---------------------------------------------------------");
		
		gi.printGovernmentID();
		}

}
