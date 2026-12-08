package com.jspider.NumberSystemProgram;

public class PallindromeSum {
	public static void main(String[] args) {
		int n=500; int sum=0;
		for(int i=1;i<=n;i++) {
			if(isPallindrome(i)) {
				sum=sum+i;
				//System.out.println(i);
			}
		}
		System.out.println(sum);
	}
	public static boolean isPallindrome(int n) {
		int rev=0; int temp=n;
		while(n>0) {
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
		}
		return temp==rev;
	}
}
