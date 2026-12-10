package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class PrintArray {
	public static void main(String[] args) {
		int a[]= {10,20,30,40};
  //or  int a[]=new int[] {10,20,30,40};
		for(int i=0;i<=a.length-1;i++) {
			System.out.print(a[i]+ " ");
		}
		//Another way using predefined function
		System.out.println("\n-----------------");
		System.out.println(Arrays.toString(a));
		
		//Another way using for each loop
		for(int ele:a) {
			System.out.print(ele + " ");
		}
		//Another way using Stream
		System.out.println("\n-----------------");
		Arrays.stream(a).forEach(e -> 
		System.out.print(e+" "));
		
	}
}
