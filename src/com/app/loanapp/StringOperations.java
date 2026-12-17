package com.app.loanapp;
import java.util.Scanner;
public class StringOperations {

	private StringOperations() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		Scanner sc = new Scanner(System.in);
		String inputString = sc.nextLine();
		
		  String str = "Hello World";   //string literals
		  String str1 = new String("Hello World"); //string object
		  String str2 = "Hello World"; //string literals
			if (str2.equals(str1)) {
				System.out.println("Both are same");
			} else {
				System.out.println("Both are not same");
			}
		  
		  System.out.println(str.length());
		  System.out.println(str.charAt(0));
		  System.out.println(str.substring(0, 5));
		  System.out.println(str.toUpperCase());
		  System.out.println(str.toLowerCase());
		  System.out.println(str.replace("Hello", "Hi"));  //will str will be changed
		   str = str.replace("Hello", "Hi");
		  System.out.println(str.contains("World"));
		  System.out.println(str.startsWith("Hello"));
		  System.out.println(str);
		  
		  String countriesnames = "India,USA,UK,Canada";
		  
		  String countries[] = countriesnames.split(",");
		  
		  String arr[] = {"Hello", "World", "Java"};
		  String arr2[] = new String[3]; 
		  
		  arr2[0] = "Hello";	
		  
		  int number[] = {1,2,3,4,5};
		  int number2[] = new int[5];
		  int number3[][] = new int[5][4]; //two dimensional array
		  
		  //0,0, 0,1  ;
		  
		  StringBuffer sb = new StringBuffer("Hello");
		  sb.append(" World");
		  System.out.println("value of sb" +sb);
		  StringBuilder sbuilder = new StringBuilder("Hello");
		  sb.reverse();
		  sb.substring(0, 5);
		  printArray(arr);
	}

	public static void printArray(String arr[]) {
		for (String str : arr) {
			System.out.println(str);
		}
	}
}
