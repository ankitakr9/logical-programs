package com.jspider.PatternProgram;

public class TimerNumber {
	public static void main(String[] args) {
		int n = 5;
		int sp = 0, st = n;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= sp; j++) {
				System.out.print("  ");
			}
			for (int k = 1; k <= st; k++) {
				System.out.print(i + " ");
			}
			if (i <= n / 2) {
				sp++;
				st -= 2;
			} else {
				sp--;
				st += 2;

			}
			System.out.println();
		}
	}
}
