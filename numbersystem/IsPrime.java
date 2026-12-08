package com.jspider.NumberSystemProgram;

public class IsPrime {
	public static void main(String[] args) {
		int n=3;
		isPrimeCheck(n);
	}
	public static void isPrimeCheck(int n) {
		int count=1;
		for(int i=1; i<=n/2;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count == 2) {
			System.out.println(n+ " is a Prime number.");
		}
		else {
			System.out.println(n+ " is not a Prime number.");
		}
	}
}
