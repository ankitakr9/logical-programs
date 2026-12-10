package com.jspider.ArrayPrograms;

public class PrintSubarray {
	public static void main(String[] args) {
		int a[]= {-2,1,-3,5,3};
		for(int i=0;i<=a.length-1;i++) {
			for(int j=i;j<=a.length-1;j++) {
		
				for(int k=i;k<=j;k++) {
					System.out.print(a[k] + " ");
				}
				System.out.println();
			}
		}
	}
}
