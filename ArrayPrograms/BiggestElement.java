package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class BiggestElement {
	public static void main(String[] args) {
		int a[] = { 11, 22, 20, 90, 7, 101, 10 };
		int big = a[0];
		for (int i = 0; i <= a.length - 1; i++) {
			if (a[i] > big) {
				big = a[i];
			}
		}
		System.out.println("Biggest number: " + big);

		// Another way

		System.out.println("\n-------------------");
		Arrays.sort(a);
		System.out.println("After Sorting");
		System.out.println(Arrays.toString(a));
		System.out.println("Biggest ele: "+ a[a.length - 1]);
		System.out.println("\n-------------------");

		// Another way using Stream
		System.out.println("Biggest Element: "+  Arrays.stream(a).max().getAsInt());

	}
}
