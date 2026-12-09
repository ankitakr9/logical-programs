package com.jspider.PatternProgram;

public class TrianglePrime {
	public static void main(String[] args) {
		int n=4;
		int x=2;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				while(isPrime(x) ==false ) {
					
					x++;
				}
				System.out.print(x+" ");
				x++;
			}
			System.out.println();
		}
	}
		public static boolean isPrime(int n) {
			if(n<=1)
				return false;
			for(int i=2;i<=n/2;i++) {
				if(n%i==0) {
					return false;
				}
				
			}
			return true;
		}
	}

