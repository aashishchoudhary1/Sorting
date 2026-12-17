package com.app.loanapp;

public class HomeLoanProcessing extends RateCaculation implements LPorcessingInt, EligibilityCheckInt {
	public HomeLoanProcessing() {
		// TODO Auto-generated constructor stub
	}

	
	@Override
	public void processLoan(int age, double income, double loanAmount) {
		if (isEligible(age, income, loanAmount)) {
			System.out.println("You are eligible for Home Loan.");
			double interestRate = calculateInterestRate();
			System.out.println("Interest Rate: " + interestRate + "%");
			// Further processing logic can be added here
		} else {
			System.out.println("You are not eligible for Home Loan.");
		}
		

	}

	@Override
	public boolean isEligible(int age, double income, double loanAmount) {
		if (age >= MIN_AGE && income >= 20000 && loanAmount <= 500000) {
			return true;
		}
		return false;
	}

	@Override
	public double calculateInterestRate() {
		// TODO Auto-generated method stub
		return getInterestRate();
	}

	@Override
	public boolean checkFinancials(int age, double income, double loanAmount) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public double calculateEMI(double principal, int tenureInMonths) {
		// TODO Auto-generated method stub
		return 0;
	}

}
