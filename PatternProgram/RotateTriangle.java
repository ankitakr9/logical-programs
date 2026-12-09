package com.jspider.PatternProgram;

public class RotateTriangle {
	public static void main(String[] args) {
		int n=5;
		int sp=0,st=2*n-1;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=sp;j++) {
				System.out.print("  ");
			}
			for(int k=1;k<=st;k++) {
				System.out.print("* ");
			}
			System.out.println();
			sp++;
			st=st-2;
		}
	}
}
