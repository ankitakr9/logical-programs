package com.jspider.NumberSystemProgram;

public class ArmStrong {
	public static void main(String[] args) {
		//int n=1634;
		int n=153;
		if(isArmStrong(n)) {
			System.out.println("ArmStrong number");
		}else {
			System.out.println("Not a Armstrong number");
		}
		
	}
	public static boolean isArmStrong(int n) {							
		int temp=n;
		int sum=0;
		while(n>0) {
			int ld=n%10;
//			sum=sum + (ld*ld*ld*ld);
			sum=sum + (ld*ld*ld);
			n=n/10;
		}
		return sum==temp;
}
}
