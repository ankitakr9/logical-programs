package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class Sorting012 {

	public static void main(String[] args) {
		//with Nested so, time complexity will be n*n -o(n^2) 
				int a[]= {0,1,2,0,1,2};
//				for(int i=0;i<=a.length-1;i++) {  //n time
//					for(int j=i+1;j<=a.length-1;j++) { //n times
//					if(a[i]>a[j]) {
//						int temp=a[i];
//						a[i]=a[j];
//						a[j]=temp;
//					}
//				}
//				}
//				System.out.println(Arrays.toString(a));
				
		//With two separate loop so, time complexity will be n+n - O(2n)-> final complexity will be O(n)
		//if time complexity is o(2n) it will be O(n) because constant value will be ignored
			
				int count0=0,count1=0,count2=0;
				for(int i=0;i<=a.length-1;i++) {
					if(a[i]==0) {
						count0++;
						
					}else if(a[i]==1) {
						count1++;
					}else {
						count2++;
					}
				}
				for(int i=0;i<=a.length-1;i++) {
					if(count0>0) {
						a[i]=0;
						count0--;
					}
					else if(count1>0) {
						a[i]=1;
						count1--;
					}
					else {
						a[i]=2;
						count2--;
					}
				}
				System.out.println(Arrays.toString(a));
	}
	

}
