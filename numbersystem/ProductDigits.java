package com.jspider.NumberSystemProgram;

public class ProductDigits {
	public static void main(String[] args) {
		int n=345;
		System.out.print("Product of Digits: "+ProductDigit(n));
	}
	public static int ProductDigit(int n) {
		 int product=1;
		 while(n>0) {
			 int lastDigit=n%10;
			 product=product * lastDigit;
			 n=n/10;
		 }
		 return product;
	}
}
