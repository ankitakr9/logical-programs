package com.jspider.ArrayPrograms;

public class CountPallindrome {
	public static void main(String[] args) {
		int a[]= {22,121,144,123,454,600,111,99,1,1331,12321};
		int count=0;
		for(int i=0;i<=a.length-1;i++) {
			if(isPallindrome(a[i])){
				count++;
			}
		}
		System.out.println("Total Pallindrome in array: "+count);
	}
	public static boolean isPallindrome(int n) {
		int rev=0;int temp=n;
		while(n>0) {
			int dig=n%10;
			rev=rev*10+dig;
			n=n/10;
		}
		return temp == rev;
	}
}
