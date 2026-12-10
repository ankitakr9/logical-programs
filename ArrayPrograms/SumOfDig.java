package com.jspider.TestQuestions;

//WAP to print the sum of digit until we get single 
public class SumOfDig {
	public static void main(String[] args) {
		
		
		int n=01;
		//int sum=0;
		
		//not recommended
//		while(n>9) {
//			int lastdig=n%10;
//			sum=sum+lastdig;
//			n=n/10;
//			
//		}
//		System.out.println(sum);
		
		//another approach
//		while (n > 0) {
//
//            int lastdig = n % 10;
//            sum = sum + lastdig;
//            n = n / 10;
//
//            if (n == 0 && sum > 9) {
//                n = sum;
//                sum = 0;
//            }
//        }
//
//        System.out.println(sum);
		
		//Recommended approach
		while (n > 9) {

            int sum = 0;

            while (n > 0) {
                int lastdig = n % 10;
                sum = sum + lastdig;
                n = n / 10;
            }

            n = sum;
        }

        System.out.println(n);
		
	}
	
}
