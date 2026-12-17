package com.app.sort;

import java.util.concurrent.Callable;

public class FundTransfer implements Callable<Boolean>{

	private Account initiator ;
	private Account bene;
	public FundTransfer(Account a1,Account a2) {
		// TODO Auto-generated constructor stub
		
		this.initiator = a1;
		this.bene = a2;
	}
    
	public boolean transfer(Account a1,Account bene) {
		//logic
		return true;
	}

	@Override
	public Boolean call() throws Exception {
		// TODO Auto-generated method stub
		
		//call fundtransfer
		
		return null;
	}
}
