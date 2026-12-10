package com.jspider.ArrayPrograms;

public class SumOfTarget {
	public static void main(String[] args) {
		int a[]= {1,4,9,5,10,9};
		int target=6;
		for(int i=0;i<=a.length-1;i++) {
		  for(int j=i+1;j<=a.length-1;j++) {
			  if(a[i]+a[j]==target) {
				  System.out.println(a[i] + ","+a[j]);
				  return;
			  }
		  }
		}
	}
}
