package com.app.loanapp;

public interface EligibilityCheckInt {
	
	int MIN_AGE = 18;  //static final variable
	 
	//abstract method
	public boolean isEligible(int age, double income, double loanAmount);

	
	
	default boolean isEligible(int age, double income) {
		//return isEligible(age, income, 0);
		if (age > 18 && income > 20000) {
			return true;
		}
		return false;
	}
	
	public static boolean isEligibleStatic(int age, double income, double loanAmount) {
		return age >= MIN_AGE && income >= 20000 && loanAmount <= 500000;
	}

	public boolean checkFinancials(int age, double income, double loanAmount);

}
