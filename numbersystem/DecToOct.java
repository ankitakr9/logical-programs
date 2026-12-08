package com.jspider.NumberSystemProgram;

public class DecToOct {
	public static void main(String[] args) {
		int dec=75;
		System.out.println(decOct(dec));
	}
	private static String decOct(int dec) {		
		String oct="";
		while(dec>0) {
			int rem=dec%8;
			oct=rem+oct;
			dec=dec/8;
		}
		return oct;
	}
}
