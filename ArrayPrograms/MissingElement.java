package com.jspider.ArrayPrograms;

import java.util.Arrays;
public class MissingElement {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int a[]= {2,5,0,1,3};
		int n=a.length;
		int natSum=n*(n+1)/2;
		int sum=0;
		for(int i=0;i<=a.length-1;i++) {
			sum=sum+a[i];
			
			
		}
		//or using stream Api
		//int sum=Arrays.stream(a).sum();

		System.out.println(natSum-sum);
	}

}
