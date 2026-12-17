package com.app.sort;



@FunctionalInterface
public interface Payment {

	public boolean pay();
	public default boolean withdraw() {
		
		return true;
	}
}
