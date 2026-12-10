package com.jspider.ArrayPrograms;

import java.util.Arrays;
public class RotateArrayLeftKTimes {
	    public static void main(String[] args) {
	        int[] a = {10, 20, 30, 40, 50};       
		        int k = 2;
		        k=k%a.length;
		      //o(n^2)-time complexity
//		        for(int j=1;j<=k;j++) {
//		        	int temp=a[0];
//		        	for(int i=0;i<=a.length-2;i++) {
//		        		a[i]=a[i+1];
//		        	}
//		        	a[a.length-1]=temp;
//		        }
//		        System.out.println(Arrays.toString(a));
	        
	        	        
	        //O(n)-time complexity
//			        int[] temp = new int[a.length];
//			        int j = 0;	        
//			        for (int i = k; i < a.length-1; i++) {
//			            temp[j] = a[i];
//			            j++;
//			        }	     
//			        for (int i = 0; i < k; i++) {
//			            temp[j] = a[i];
//			            j++;
//			        }
//			        System.out.println(Arrays.toString(temp));
		        
		        
		   //O(n)-time complexity
		        reverse(a,0,k-1);
		        reverse(a,k,a.length-1);
		        reverse(a,0,a.length-1);		        
		        System.out.println(Arrays.toString(a));	        
	    }
	    private static void reverse(int[] a,int i,int j) {
	    	while(i<j) {
	    		int temp=a[i];
	    		a[i]=a[j];
	    		a[j]=temp;
	    		i++;j--;
	    	}
	    }
	}	
	
	

