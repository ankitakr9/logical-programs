package com.jspider.NumberSystemProgram;

public class PerfactNumber {
	public static void main(String[] args) {
		//using loop
//	int num= 6;
//	int sum= 0;
//	for(int i=1;i<=num/2;i++) {
//		sum=sum+i;
//		
//	}
//	if(sum==num) {
//		System.out.println("Perfact Number");
//		
//	}
//	else {
//		System.out.println("Not a perfact number");
		
//	}
		
		//by using function
		
		int n=6;
		isPerfact( n);
		
}
	public static void isPerfact(int n) {
		int sum=0;
		for(int i=1; i<=n/2;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
			
		}
		if(sum==n) {
			System.out.println("Perfact number");
		}
		else{
			System.out.println("Not a perfact number");
		}
	}
}
