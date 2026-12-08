package com.jspider.NumberSystemProgram;

public class CountNonPrimeDigits {
	public static void main(String[] args) {
		int n=23589015;
		System.out.println("Total Non-Prime in this digit are: "+CountNonPrime(n));
	}
	public static int CountNonPrime(int n) {
		int count=0;
		while(n>0) {
			int lastDigit=n%10;
			if(lastDigit == 0 || lastDigit==1 || lastDigit ==4 || lastDigit ==6 || lastDigit == 8 || lastDigit==9) {
				count++;
			}
			n=n/10;
		}
		return count;
}
}
