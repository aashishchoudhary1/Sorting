package com.app.loanapp;

import java.util.Scanner;

import com.app.dto.CarLoan;
import com.app.dto.*;
public class LoanProcessStartSteps {

	//package level --default
	LPorcessingInt loanProcessing = null;
	public LoanProcessStartSteps(LPorcessingInt loanProcessingobj) {
		// TODO Auto-generated constructor stub
		this.loanProcessing = loanProcessingobj;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//if i want to process homeloan ,I will pass home if i want to process carloan, i will pass car if PASS CAR i want to process goldloan, i will pass gold
		Scanner scanner = new Scanner(System.in);
		
		   String input =  scanner.next();
		   int age = scanner.nextInt();
		   double income = scanner.nextDouble();
		   double loanAmount = scanner.nextDouble();
		
		LoanProcessStartSteps obj = null;
		
		if(input.equalsIgnoreCase("home")) {
			 obj = new LoanProcessStartSteps(new HomeLoanProcessing());
			} else if (input.equalsIgnoreCase("car")) {
				 obj = new LoanProcessStartSteps(new CarLoanProcessing());
			} else if (input.equalsIgnoreCase("gold")) {
				 obj = new LoanProcessStartSteps(new GoldLoanProcessing());
			}

			try {
				obj.loanProcessing.processLoan(age, income, loanAmount);
				//if (obj == null) {
				//	throw new Exception("Invalid loan type input. Please enter 'home', 'car', or 'gold'.");
				//}
			} catch (Exception e) {
				System.out.println(e.getMessage() + " Please enter 'home', 'car', or 'gold'.");
				scanner.close();
				return;
			}
		
		  
	}

	
}
