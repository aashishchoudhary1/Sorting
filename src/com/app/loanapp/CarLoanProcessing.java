package com.app.loanapp;

public class CarLoanProcessing
implements LPorcessingInt
    {

	public CarLoanProcessing() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public void processLoan(int age, double income, double loanAmount) {
		// TODO Auto-generated method stub
		System.out.println("Processing Car Loan for age: " + age + ", income: " + income + ", loan amount: " + loanAmount);
	}

	
}
