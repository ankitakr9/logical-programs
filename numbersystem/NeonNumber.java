package com.jspider.NumberSystemProgram;

public class NeonNumber {
	public static void main(String[] args) {
		int n = 9;
		if (isNeon(n)) {
			System.out.println("Neon Number");
		} else {
			System.out.println("Not a Neon Number");
		}
	}

	public static boolean isNeon(int n) {
		int sq = n * n;
		int sum = 0;
		while (sq > 0) {
			int lastDigit = sq % 10;
			sum = sum + lastDigit;
			sq = sq / 10;
		}
		return sum == n;
	}
}
