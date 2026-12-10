package com.jspider.ArrayPrograms;

public class CheckSortedOrNot {
	public static void main(String[] args) {
		int a[]= {20,30,40,80,90};
		if(isAsc(a) || isDesc(a)) {
			System.out.println("Sorted");
		}else {
			System.out.println("Not Sorted");
		}
	}

	private static boolean isAsc(int[] a) {
		for(int i=0;i<=a.length-2;i++) {
			if(a[i]>a[i+1]) {
				return false;
			}
		}
		return true;
	}
	private static boolean isDesc(int[] a) {
		for(int i=0;i<=a.length-2;i++) {
			if(a[i]<a[i+1]) {
				return false;
			}
		}
		return true;
	}
}
