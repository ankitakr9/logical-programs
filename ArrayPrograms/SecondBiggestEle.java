package com.jspider.ArrayPrograms;

public class SecondBiggestEle {
	public static void main(String[] args) {
		int a[]= {10,20,40,90,70,100};
		int big=a[0];
		int sec=a[0];
		for(int i=1;i<=a.length-1;i++) {
			if(a[i]>big) {
				sec=big;
				big=a[i];
			}
			else if(a[i]>sec && a[i]!=big) {
				sec=a[i];
			}
			
		}
		System.out.println(sec);
	}
}
