package com.app.loanapp;

public class GoldLoanProcessing implements LPorcessingInt {

	public GoldLoanProcessing() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public void processLoan(int age, double income, double loanAmount) {
		// TODO Auto-generated method stub
		System.out.println("Processing Gold Loan for age: " + age + ", income: " + income + ", loan amount: " + loanAmount);
	}

}
