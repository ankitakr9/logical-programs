package com.jspider.NumberSystemProgram;

public class SumDigits {
	public static void main(String[] args) {
		int n=3456;
		System.out.print("Sum of Digits: " +SumDigit(n));
	}
	public static int SumDigit(int n) {
		 int sum=0;
		 while(n>0) {
			 int lastDigit=n%10;
			 sum=sum+lastDigit;
			 n=n/10;
		 }
		 return sum;
	}
}
