package com.jspider.ArrayPrograms;

import java.util.Arrays;

//Arrays.stream(a) → O(1) to create the stream
//distinct() → O(n) on average, because it uses a set internally to keep track of already-seen elements
//toArray() → O(n) to create the result array
//Arrays.toString(b) → O(n) to print the elements
//Therefore:
//Time Complexity = O(n)<---------------------------------
//where n = number of elements in the input array.
//💾 Space Complexity
//distinct() needs extra space to store the unique elements.
//In the worst case, when all elements are unique, it can store n elements.
//The output array b also contains up to n elements.
//So:
//Space Complexity = O(n)<----------------------------------
public class RemoveEleUsingStream {
	public static void main(String[] args) {
		int a[]= {20,10,30,70,40,30,20,10};
		int[] b=Arrays.stream(a).distinct().toArray();
		
		System.out.println(Arrays.toString(b));
	}
}
