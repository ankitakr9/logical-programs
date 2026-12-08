package com.jspider.NumberSystemProgram;

public class ReverseNumber {
	public static void main(String[] args) {
		int n=234;
		System.out.println(ReversedNum(n));
			
		
	}
	public static int ReversedNum(int n) {
		int rev=0;
		while(n>0) {
			int lastDigit=n%10;
			rev=rev*10+lastDigit;
			n=n/10;
		}
		return rev;
	}
}
