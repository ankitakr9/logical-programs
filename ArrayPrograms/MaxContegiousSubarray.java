package com.jspider.ArrayPrograms;

public class MaxContegiousSubarray {
	    public static void main(String[] args) {
	        int[] a = {2,7,8,9,10,15,16};
	  //time complexity-O(n)
		//	        int count = 0;
		//	        int max = 0;
		//	        for (int i = 0; i < a.length; i++) {
		//	            if (a[i] == 1) {
		//	                count++;
		//	                if (count > max) {
		//	                    max = count;
		//	                }
		//	            } else {
		//	                count = 0;
		//	            }
		//	        }
		//	        System.out.println(max);
	 
	  //time complexity-O(n)
	        int currlength=1,maxlength=0;
	        for(int i=0;i<=a.length-2;i++) {
	        	if(a[i]+1 == a[i+1]) {
	        		currlength++;
	        	}
	        	else {
	        		if(currlength > maxlength) {
	        			maxlength=currlength;
	        		}
	        		currlength=1;
	        	}
	        }
	        //to compare with last contegious sub array length
	        if(currlength>maxlength) {
	        	maxlength=currlength;
	        }
	        System.out.println(maxlength);
	    }
	}