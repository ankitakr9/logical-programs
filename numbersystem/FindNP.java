package com.jspider.NumberSystemProgram;

public class FindNP {
	public static int FindNPVal(int n, int p) {
		return Math.powExact(n,p);
		
	}
	public static void main(String[] args) {
		System.out.println(FindNPVal(2,5));
	}
}
