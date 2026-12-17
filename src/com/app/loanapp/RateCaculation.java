package com.app.loanapp;

public abstract class RateCaculation {

	public RateCaculation() {
		// TODO Auto-generated constructor stub
	}
	
	public double getInterestRate() {
		return 8.33;
	}
    
	  public abstract double calculateInterestRate();
	  
	  public abstract double calculateEMI(double principal, int tenureInMonths);
}
