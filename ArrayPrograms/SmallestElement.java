package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class SmallestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 11, 22, 20, 90, 7, 101, 10 };
		int small = a[0];
		for (int i = 0; i <= a.length - 1; i++) {
//			if (a[i] < small) {
//				small = a[i];
//				
			//or this one
				small=Math.min(small, a[i]);
			//}
		}
		System.out.println("Smallest ele: " + small);

		// Another way

		System.out.println("\n-------------------");
		
		Arrays.sort(a);
		System.out.println("After Sorting");
		System.out.println(Arrays.toString(a));
		System.out.println("Smallest ele: "+a[0]);

		// Another way using Stream
		System.out.println("\n---------------");
		System.out.println("Smallest Ele:" +Arrays.stream(a).min().getAsInt());


	}

}
