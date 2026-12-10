package com.jspider.ArrayPrograms;
//Time Complexity = O(n log n)
//Space Complexity = O(n)
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class NthBiggestAndSmallestEleusingCollection {
	public static void main(String[] args) {
		int a[] = { 20, 40, 30, 40, 20, 70 };
		HashSet hs = new HashSet();
		int n = 2;
		for (int i = 0; i <= a.length - 1; i++) {
			hs.add(a[i]);
		}
		ArrayList al = new ArrayList(hs);
		Collections.sort(al);
		if (n >= 1 && n <= al.size()) {
			System.out.println(al.get(n - 1) + " Smallest");
			System.out.println(al.get(al.size() - n) + " Biggest");
		} else {
			System.out.println("Invalid n Value");
		}
	}
}
