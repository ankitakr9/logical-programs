package com.jspider.NumberSystemProgram;

public class EvenDigitsSum {
	public static void main(String[] args) {
		int n=2635;
		System.out.println("Sum of Even Digits: "+EvenDigits(n));
	}
	public static int EvenDigits(int n) {
	int sum=0;
	 while(n>0) {
		 
		 int lastDigit=n%10;
		 if(lastDigit%2==0) {
		    sum=sum+lastDigit;
		 }
		 n=n/10;
	 }
	 return sum;
}
}
