package com.jspider.NumberSystemProgram;

public class CountDigits {
	public static void main(String[] args) {
		int n=3456;
		System.out.print( "Total Digits are: "+CountDigits1(n));
	}
	public static int CountDigits1(int n) {
		 int count=0;
		 while(n>0) {
			 int lastDigits=n%10;
			 count++;
			 n=n/10;
		 }
		 return count;
		}
		
}
