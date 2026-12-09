package com.jspider.PatternProgram;

public class TriangleNum6 {
	public static void main(String[] args) {
		int n=7;
		int d = 1;
		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= d; j++) {
				System.out.print(j+" ");
			}
			if (i <= n / 2) {

				d++;
			} else {

				d--;

			}
			System.out.println();
		}
	}
}
