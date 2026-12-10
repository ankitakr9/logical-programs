package com.jspider.ArrayPrograms;

import java.util.ArrayList;
import java.util.HashSet;
//Time Complexity = O(n) average case.
//Space Complexity = O(n)
public class RemoveDuplicateEleUsingArrayList {
	public static void main(String[] args) {
		int a[]= {20,30,10,50,80,90,10,20,80};
		HashSet hs=new HashSet();
		for(int i=0;i<=a.length-1;i++) {
			hs.add(a[i]);
		}
		ArrayList al=new ArrayList(hs);
		System.out.println(al);
	}
}
