package com.jspider.ArrayPrograms;


public class Arraybasic {
	
	public static void main(String[] args) {
		int a[]=new int[4];
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		System.out.print(a[0] +" ");
		System.out.print(a[1] +" ");
		System.out.print(a[2] +" ");
		System.out.print(a[3] +" ");
		System.out.println(a[4]);//ArrayIndexOutOfBoundsException error
		
	}
	
}
