package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class CheckAscendingOrNot {
	public static void main(String[] args) {
		int a[]= {20,30,40,80,90};
		if(checkAscending(a)) {
			System.out.println("In ASC Order");
		}else {
			System.out.println("Not in ASC Order");
		}
	}

	private static boolean checkAscending(int[] a) {
		for(int i=0;i<=a.length-2;i++) {
			if(a[i]>a[i+1]) {
				return false;
			}
		}
		return true;
	}
}
