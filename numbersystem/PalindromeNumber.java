package com.jspider.NumberSystemProgram;

public class PalindromeNumber {
	public static void main(String[] args) {
		int n=121;
		if(isPallindrome(n)) {
			System.out.println("Pallindrome number");
		}
		else {
			System.out.println("Not a pallindrome number");
		}
	}
	public static boolean isPallindrome(int n) {
		int rev=0; int temp=n;
		while(n>0) {
			int lastDigit=n%10;
			rev=rev*10+lastDigit;
			n=n/10;
		}
		return rev==temp;
		
	}
}
