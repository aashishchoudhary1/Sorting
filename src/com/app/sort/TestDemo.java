package com.app.sort;

import java.util.ArrayList;

public class TestDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
       int arr[] = {1,2,3,1,1,1,1,2,3,2,2,2,2,3,2,3,2};
       
       ArrayList<Integer> numlist = new ArrayList<Integer>();
       
       boolean firstcondition = false;
       
       int firstelement = arr[0];
       
           for(int i=0;i<arr.length;i++)
       
           {
        	   if(i == arr.length || i>arr.length)
        	   {
        		   break;
        	   }
        	   firstelement = arr[i];
        	   if(firstelement==arr[i+1]) {
        		   
        		   firstcondition = true;
        		   
        		   System.out.println("no "+arr[i]);
        		   
        		   if(numlist.contains(i))
        		   numlist.add(i);
        		   
        		      i++;
        		
        		  //    System.out.println("no "+i);
        	   }
        	   
           }
	}

}
