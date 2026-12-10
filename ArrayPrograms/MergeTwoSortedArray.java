package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class MergeTwoSortedArray {
	
	
	
    public static void main(String[] args) {

        int a[] = {10, 30, 50, 70};
        int b[] = {20, 40, 60, 80};

        System.out.println(Arrays.toString(merge(a, b)));
    }

	
	//iw will work but approach is not correct but not recommonded
//    private static int[] merge(int[] a, int[] b) {
//
//        int c[] = new int[a.length + b.length];
//
//        for (int i = 0; i < a.length; i++) {
//            c[i] = a[i];
//        }
//
//        for (int i = 0; i < b.length; i++) {
//            c[a.length + i] = b[i];
//        }
//
//        Arrays.sort(c);
//
//        return c;
//    }
	
	//Another Approach but this is recommonded
    private static int[] merge(int[] a, int[] b) {
    	int c[]= new int[a.length+b.length];
		int i=0,j=0,k=0;
		while(i<=a.length-1 && j<=b.length-1) {
			if(a[i]<b[j]) {
			c[k++]=a[i++];
			}else {
				c[k++]=b[j++];
			}
			
		}
		while(i<=a.length-1) {
			c[k++]=a[i++];
		}
		while(j<=b.length-1) {
			c[k++]=b[j++];
		}
		
    	
		return c;
		
	}

    
    
}
