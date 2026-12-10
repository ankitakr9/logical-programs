package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {22,11,44,77,100};
		System.out.print(Arrays.toString(reverse(a)));
	}
	public static int[] reverse(int a[]) {
		int i=0,j=a.length-1;
		while(i<j) {
			int temp=a[i];
			a[i]=a[j];
			a[j]=temp;
			i++;j--;
		}
		return a;
	}

}
