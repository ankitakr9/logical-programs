package com.jspider.NumberSystemProgram;

public class ArmStrongNum {
	public static void main(String[] args) {
		int n=153;
		if(isArmStrong(n)) {
			System.out.println("ArmStrong");
			
		}else {
			System.out.println("Not a ArmStrong");
		}
	}
	public static boolean isArmStrong(int n) {
		int count=countDigits(n);
		int sum=0;
		int temp=n;
		while(n>0) {
			int digit =n%10;
			int pow=power(digit,count);
			sum=sum+pow;
			n=n/10;
			
		}
		return sum==temp;
	}
	public static int power(int n,int p) {
		int pow=1;
		for(int i =1; i<=p;i++) {
			pow=pow*n;
		}
		return pow;
	}
	public static int countDigits(int n) {
		int count=0;
		
		while(n>0) {
			int digit =n%10;
			count++;
			n=n/10;
		}
		return count;
	}
}
