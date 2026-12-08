package com.jspider.NumberSystemProgram;

public class DivisorEven {
	public static void main(String[] args) {
//		 int num =10;
//         int a=1;
//         int b=num/2;
//         while(a<=b){
//         if(num%a==0){
//         System.out.println(a);
//         }
//         a++;
		
		//or using for loop 
		int num =50;
		for(int i=1; i<=num/2;i++) {
			if(num%i==0) {
				System.out.println(i);
			}
		
	}
		System.out.println(num);
}
}
