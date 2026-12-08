package com.jspider.NumberSystemProgram;

public class BinToDec {

	public static void main(String[] args) {
		int bin=11010;
		System.out.println(binToDec(bin));

	}
	private static int binToDec(int bin) {
		int sum=0;
		int p=0;
		while(bin>0){
			int digit=bin%10;
			int pow=(int)Math.powExact(2, p);
			sum=sum+digit*pow;
			bin=bin/10;
			p++;
		}
		return sum;
	}
}
