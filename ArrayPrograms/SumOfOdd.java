package com.jspider.ArrayPrograms;

public class SumOfOdd {
	public static void main(String[] args) {
		int a[] = {2,3,10,21,90,31};
		int sum=0;
		for(int i=1;i<=a.length-1;i++) {
			if(a[i]%2 != 0) {
				sum=sum+a[i];
			}
			
		}
		System.out.print("Sum of odd number: "+sum);
	}
}
