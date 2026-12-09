package com.jspider.PatternProgram;

public class StarPattern {
	public static void main(String[] args) {
		int n = 5;
		int st = 1;
		for (int i = 1; i <= n; i++) {

			for (int k = 1; k <= st; k++) {
				System.out.print("* ");
			}
			if (i <= n / 2) {

				st++;
			} else {

				st--;

			}
			System.out.println();
		}
	}
}
