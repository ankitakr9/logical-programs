package com.jspider.PatternProgram;

public class CharRowSame {
	public static void main(String[] args) {
		int n=5;
//		char ch='A';
//		for(int i=1;i<=n;i++) {
//			for(int j=1;j<=5;j++) {
//				System.out.print(ch + " ");
//				
//			}
//			ch++;
//			
//			System.out.println();
//		}
		
		//or
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=5;j++) {
				System.out.print((char)(i+64)+ " ");//A=65
				
			}
			
			
			System.out.println();
		}
	}
	
	
}
