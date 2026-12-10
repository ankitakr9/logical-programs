package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class SortArrayAscending {
	public static void main(String[] args) {
		int a[]= {40,30,10,20};
		for(int i=0;i<=a.length-1;i++) {//time complexity will be o(n^2)
			for(int j=i+1;j<=a.length-1;j++) {
			if(a[i]>a[j]) {
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;
			}
		}
		}
		System.out.println(Arrays.toString(a));
	}
}
