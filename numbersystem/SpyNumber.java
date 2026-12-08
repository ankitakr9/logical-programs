package com.jspider.NumberSystemProgram;

public class SpyNumber {
	public static void main(String[] args) {
		int n=1124;
		if(isSpy(n)) {
			System.out.println("Spy number");
		}else {
			System.out.println("Not a Spy");
		}
	}
	public static boolean isSpy(int n) {
		int sum=0;
		int prod=1;
		while(n>0) {
			int lastDigit=n%10;
			sum=sum+lastDigit;
			prod=prod*lastDigit;
			n=n/10;
		}
		return sum==prod;
	}
}
