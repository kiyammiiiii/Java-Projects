package encapsulation;

public class Employee {

		private String empID;
	    private String LastName;
	    private String FirstName;
	    private String MiddleInitial;
	    private double basicPay;
	    private double incentivePay;
	    private double houseRentAllowance;
	    private double MealAllowance;
	    private double providentFund;
	    private double professionalTax;
	    private double loan;
	    
	    
	
		
		public String getEmpID() {
			return empID;
		}

		public void setEmpID(String empID) {
			this.empID = empID;
		}

		public String getLastName() {
			return LastName;
		}

		public void setLastName(String lastName) {
			LastName = lastName;
		}

		public String getFirstName() {
			return FirstName;
		}

		public void setFirstName(String firstName) {
			FirstName = firstName;
		}

		public String getMiddleInitial() {
			return MiddleInitial;
		}

		public void setMiddleInitial(String middleInitial) {
			MiddleInitial = middleInitial;
		}

		public double getBasicPay() {
			return basicPay;
		}

		public void setBasicPay(double basicPay) {
			this.basicPay = basicPay;
		}

		public double getIncentivePay() {
			return incentivePay;
		}

		public void setIncentivePay(double incentivePay) {
			this.incentivePay = incentivePay;
		}

		public double getHouseRentAllowance() {
			return houseRentAllowance;
		}

		public void setHouseRentAllowance(double houseRentAllowance) {
			this.houseRentAllowance = houseRentAllowance;
		}

		public double getMealAllowance() {
			return MealAllowance;
		}

		public void setMealAllowance(double mealAllowance) {
			MealAllowance = mealAllowance;
		}

		public double getProvidentFund() {
			return providentFund;
		}

		public void setProvidentFund(double providentFund) {
			this.providentFund = providentFund;
		}

		public double getProfessionalTax() {
			return professionalTax;
		}

		public void setProfessionalTax(double professionalTax) {
			this.professionalTax = professionalTax;
		}

		public double getLoan() {
			return loan;
		}

		public void setLoan(double loan) {
			this.loan = loan;
		}

		public double getTotalEarnings() {
	        return basicPay + incentivePay + houseRentAllowance + MealAllowance;
	    }

	    public double getTotalDeduction() {
	        return providentFund + professionalTax + loan;
	    }

	    public double getNetPay() {
	        return getTotalEarnings() - getTotalDeduction();
	    }
	    
	    
}
