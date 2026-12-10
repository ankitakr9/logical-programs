package com.jspider.ArrayPrograms;
//Time Complexity = O(n log n)
//Space Complexity = O(n)
import java.util.Arrays;

public class NthSmallestAndBiggestUsingStream {
	public static void main(String[] args) {
		int a[]= {20,30,50,40,70,10,20,60};
		int b[]=Arrays.stream(a).distinct().sorted().toArray();
		int n=2;
		if (n >= 1 && n<=b.length) {
			System.out.println(b[n - 1] + " Smallest");
			System.out.println(b[b.length-n]+ " Biggest");
		} else {
			System.out.println("Invalid n Value");
		}
	}
}
