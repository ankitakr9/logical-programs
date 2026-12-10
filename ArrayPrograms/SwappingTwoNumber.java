package com.jspider.ArrayPrograms;

public class SwappingTwoNumber {
	public static void main(String[] args) {
		System.out.println("with temp variable"); 

		int a = 10;
		int b = 30;
		int temp = a;
		a = b;
		b = temp;
		System.out.println(a);
		System.out.println(b);

		System.out.println("without using temp variable");
		int x = 10;
		int y = 20;
		x = x + y;
		y = x - y;
		x = x - y;
		System.out.println(x);
		System.out.println(y);
		
		System.out.println("without using temp variable and arithmatic operator"); 
		int m = 10;
		int n = 20;

		m = m ^ n;
		n = m ^ n;
		m = m ^ n;

		System.out.println(m);
		System.out.println(n);
	}
}
