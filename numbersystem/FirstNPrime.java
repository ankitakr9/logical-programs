package com.jspider.NumberSystemProgram;

public class FirstNPrime {

	public static void main(String[] args) {
		int n=10;
		int i=2,count=0;
		while(true) {
			if(isPrime(i)) {
				System.out.println(i);
				count++;
				if(count==n)
					break;
			}
			i++;
		}

	}
	public static boolean isPrime(int n) {
		if(n<=1) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}

}
