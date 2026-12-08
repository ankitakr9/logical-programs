package com.jspider.NumberSystemProgram;

public class DecToBin {
	public static void main(String[] args) {
		int dec = 18;
		System.out.println(decOct(dec));
	}

	private static String decOct(int dec) {
		String bin = "";
		while (dec > 0)
		{
			int rem = dec % 2;
			bin = rem + bin;
			dec = dec / 2;
		}
		return bin;
	}
}