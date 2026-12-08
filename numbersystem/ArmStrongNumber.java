package com.jspider.NumberSystemProgram;
//recommanded approach
public class ArmStrongNumber {
	public static void main(String[] args) {
		int n=153;
		System.out.println(isArmStrong(n)?"ArmStrong":"not ArmStrong");
	}
	public static boolean isArmStrong(int n) 
	{
		 int count =(n+"").length(); 
		 int sum=0,temp=n;
		while(n>0)
		{
			sum+=Math.pow(n%10, count);
			n=n/10;
		}
		return sum==temp;
	}
}
