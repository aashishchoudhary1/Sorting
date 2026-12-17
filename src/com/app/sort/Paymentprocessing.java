package com.app.sort;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Stream;
import java.util.*;
public class Paymentprocessing {

	public Paymentprocessing() {
		// TODO Auto-generated constructor stub
	}
  public static void main(String args[]) {
	  
	  Payment py = ()->{System.out.println("Inside new pay");return true;};
	  ExecutorService  esc= Executors.newFixedThreadPool(4);
	  
	  //fundtransfer will task 
	  List<String> trasferslist = new ArrayList<String>();
	  
	  Stream<String> str = trasferslist.parallelStream();
	   
	//  str.
	         
	  
	  //String paymendetails = Accenture ltd , 322224432432432, ICICI0000123,120000,Aashish,3112312321,HDFC00023445,18-07-2026
	  for (int i=0;i<trasferslist.size();i++) {
		  Account a1 = null;
		  Account a2 = null;
		  FundTransfer f1 = new FundTransfer(a1,a2);
	    esc.submit(f1);
	  }
	  
	  esc.shutdown();
  }
}
