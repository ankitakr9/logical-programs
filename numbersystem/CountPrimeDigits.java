package com.jspider.NumberSystemProgram;

public class CountPrimeDigits {
	public static void main(String[] args) {
	int n=235895;
	 System.out.println("Total Prime in this digit are: " +CountPrime(n));
}
 public static int CountPrime(int n) {
	int count=0;
	while(n>0) {
		int lastDigit=n%10;
		
		if(lastDigit == 2 || lastDigit ==3 || lastDigit ==5 || lastDigit ==7) {
			count++;
		}
		
		n=n/10;
	}
	return count;
}
}
