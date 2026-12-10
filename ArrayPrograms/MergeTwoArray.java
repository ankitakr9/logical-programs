package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class MergeTwoArray {

	public static void main(String[] args) {
		int a[] = { 10, 20, 40, 50, 30 };
		int b[] = { 100, 200, 300, 400, 700 };
		System.out.println(Arrays.toString(merge(a, b)));

	}

	private static int[] merge(int[] a, int[] b) {
		int c[] = new int[a.length + b.length];
		for (int i = 0; i <= a.length - 1; i++) {
			c[i] = a[i];
		}
		for (int i = 0; i <= b.length - 1; i++) {
			c[a.length + i] = b[i];
		}
		return c;

	}
}
