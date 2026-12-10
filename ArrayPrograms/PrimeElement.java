package com.jspider.ArrayPrograms;

public class PrimeElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {11,22,1,2,0,13,89,1};
		
		for(int i=0;i<=a.length-1;i++) {
			if(isPrime(a[i])) {
				System.out.print(a[i]+ " ");
			}
		}
	}
	public static boolean isPrime(int n) {
		if(n<=1) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%2==0) {
				return false;
			}
		}
		return true;
	}

}
