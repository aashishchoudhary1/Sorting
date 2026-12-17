package com.app.sort;

import java.util.concurrent.atomic.AtomicInteger;

public class Counting {

	public Counting() {   //cannot 
		// TODO Auto-generated constructor stub
	}

	private AtomicInteger count ; //not threadsafe - inconsistancy
	
	public   boolean increment() {
		
		synchronized(this) {
		count.getAndIncrement();
		}
		return true;
	}
	
	public int getCountValue() {
		return count.get();
	}
}
