package com.jspider.NumberSystemProgram;

public class CountFactors {
	public static void main(String[] args) {
		int n=30;
		int count=1;
		for(int i=1; i<=n/2;i++) {
			if(n%i==0) {
				count++;
			}
		}
		System.out.println("Total Factors are: "+count);
	}
}
