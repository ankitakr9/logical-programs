package com.jspider.PatternProgram;

public class TriangleComb1 {
	public static void main(String[] args) {
		
		int n = 4;
		int sp =2*n-3;
		for(int i=1;i<=n;i++) {
		for(int j=1;j<=i;j++) {
			System.out.print("* ");
			
		}
		for(int k=1;k<=sp;k++) {
			System.out.print("  ");
		}
		for(int l=1;l<=i;l++) {
			if(i == n && l==i)
				break;
			System.out.print("* ");
		}
		
			System.out.println();
			sp=sp-2;
		}
}
}