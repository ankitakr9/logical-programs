package com.jspider.ArrayPrograms;

import java.util.Arrays;

public class MergeTwoArrayInZigZag {

    public static void main(String[] args) {

        int a[] = {10, 20, 30,70,40};
        int b[] = {100, 200, 300, 500, 400,700,800,900,100,200};

        System.out.println(Arrays.toString(zigzag(a, b)));
    }

	

    //it will work but not recommonded
//    private static int[] zigzag(int[] a, int[] b) {
//
//        int c[] = new int[a.length + b.length];
//
//        int idx = 0;
//
//        for (int i = 0; i <= a.length-1; i++) {
//
//            c[idx++] = a[i];
//
//            if (i < b.length) {
//                c[idx++] = b[i];
//            }
//        }
//
//        
//        for (int i = a.length; i < b.length; i++) {
//            c[idx++] = b[i];
//        }
//
//        return c;
 //   }
    
    //this approach will work
    private static int[] zigzag(int[] a, int[] b) {
		int c[]= new int[a.length+b.length];
		int i=0,j=0,k=0;
		while(i<=a.length-1 && j<=b.length-1) {
			c[k++]=a[i++];
			c[k++]=b[j++];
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
