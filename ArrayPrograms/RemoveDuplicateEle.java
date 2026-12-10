package com.jspider.ArrayPrograms;

import java.util.Arrays;
import java.util.HashSet;

public class RemoveDuplicateEle {

    public static void main(String[] args) {
    	
        int[] a = {10, 20, 10, 30, 20, 40};
        
        //Approach 1
        
//        Arrays.sort(a);
//
//        System.out.print(a[0] + " ");
//
//        for (int i = 1; i < a.length; i++) {
//
//            if (a[i] != a[i - 1]) {
//                System.out.print(a[i] + " ");
//            }
//        }
        
      // Approach  2
//        Time Complexity: O(n) average
       // Space Complexity: O(n)
        //HashSet.add() is O(1) average, and we process the array and unique elements a constant number of times.
        
        int[] b=removeDuplicateEle(a);
        
        System.out.println(Arrays.toString(b)); 
        
        
        
    }

	private static int[] removeDuplicateEle(int[] a) {
		// TODO Auto-generated method stub
		HashSet<Integer> hs= new HashSet();
		for(int i=0;i<=a.length-1;i++) {
			hs.add(a[i]);//adding a array element into hs
			
		}
		int b[]=new int[hs.size()];
		int i=0;
		for(int ele : hs) {
			b[i]=ele;
			i++;
		}
		return b;
	}
}