package com.jspider.ArrayPrograms;

import java.util.Arrays;
import java.util.HashSet;

public class NthSmallestEle {

    public static void main(String[] args) {
    	
        int[] a = {10, 5, 20,7, 8, 15};//5,7,8,10,15,20
        
        //Approach 1
        
//        int n = 3;
//        
//
//        Arrays.sort(a);
//
//        int result = a[n-1];
//
//        System.out.println(result);
        
        //Approach 2
        int[] b=removeDuplicateEle(a);
        int n=2;
        Arrays.sort(b);
        System.out.println(Arrays.toString(b)); 
        if(n>=1 && n<=b.length) {
        	System.out.println(b[n-1]+ " smallest");
        }
        else {
        	System.out.println("Invalid n value.");
        }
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