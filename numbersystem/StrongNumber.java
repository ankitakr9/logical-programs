package com.jspider.NumberSystemProgram;

public class StrongNumber {
	public static void main(String[] args) {
		int n=145;
		if(isStrong(n)) {
			System.out.println("Strong number");
		}else {
			System.out.println("Not a Strong number");
		}
		
	}
	private static boolean isStrong(int n) {
		int sum=0;
		int temp=n;
		while(n>0) {
			int lastDigit=n%10;
			int fact=factorial(lastDigit);
			sum=sum+fact;
			n=n/10;
		}
		return sum==temp;
	}
	public static int factorial(int n) {
		int fact =1;
		for(int i=1;i<=n;i++) {
			fact=fact*i;
		}
		return fact;
	}
}
