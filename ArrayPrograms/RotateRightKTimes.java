package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class RotateRightKTimes {

	public static void main(String[] args) {
		int a[] = { 20, 30, 60, 90, 80 };
		int k = 2;
		k = k % a.length;
		reverse(a, 0, a.length - 1);
		reverse(a, 0, k - 1);
		reverse(a, k, a.length - 1);
		System.out.println(Arrays.toString(a));
	}

	private static void reverse(int[] a, int i, int j) {
		while (i <j) {
			int temp = a[i];
			a[i] = a[j];
			a[j] = temp;
			i++;
			j--;

		}
	}

}
