package com.jspider.PatternProgram;

public class Triangle {
	public static void main(String[] args) {
		int n=5;
		int sp=n-1,st=1;
		for(int i=1; i<=n;i++) {
			for(int j=1;j<=sp;j++) {
				System.out.print("  ");
			}
			for(int k=1;k<=st;k++) {
				if(k==1 || k==st || i ==n) {
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
			sp--;
			st=st+2;
		}
		
		
	}
}
