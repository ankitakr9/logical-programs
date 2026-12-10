package com.jspider.PatternProgram;

public class TriangleHalf {
	public static void main(String[] args) {
		int n=5;
		// int sp=n-1,st=1;
		// for(int i=1;i<=n;i++) {
		// 	for(int j=1;j<=sp;j++) {
		// 		System.out.print("  ");
		// 	}
		// 	for(int k=1;k<=st;k++) {
		// 		System.out.print("* ");
		// 	}
		// 	System.out.println();
		// 	sp--;
		// 	st=st+2;
		// }
		for(int i=1;i<=n;i++){
			for(int j=1;j<=n-i;j++){
				System.out.print(" ");
			}
			for(int k=1;k<=2*i-1;k++){
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
