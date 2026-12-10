package com.jspider.ArrayPrograms;

public class MaxSumOfSubArray {
	public static void main(String[] args) {
		int[] a = { 2, -1, 3, -2, 1};

		// to store maximum sum of sub array
		int maxsum = Integer.MIN_VALUE;
		// worst approach time complexity -O(n^3)
//	        for(int i=0;i<=a.length-1;i++)//starting index
//	        {
//	        	for(int j=i;j<=a.length-1;j++) //end index
//	        	{
//	        		int currsum=0;//to store cursum of subarray
//	        		for(int k=i;k<=j;k++) {
//	        			//making sum or sub array elements
//	        			currsum=currsum+a[k];
//	        		}
//	        		//comparing currsum of maxsum and updating max one
//	        		maxsum=Math.max(maxsum, currsum);
//	        	}
//	        }
//	        System.out.println(maxsum);

		// Another approach- O(n^2)-tc

//	        for(int i=0;i<a.length-1;i++) {
//	        	int currsum =0;//to store current sum of sub array
//	        	for(int j=i;j<=a.length;j++) {
//	        		//adding current element into prev sum(currsum)
//	        		currsum=currsum+a[j];
//	        		//comparing currsum & maxsum & updating maximum one 
//	        		maxsum=Math.max(maxsum, currsum);
//	        	}
//	        }
//	        
//	           System.out.println(maxsum);

		// best approach and recommanded tc-O(n) using kadane's algorithm
		int currsum = 0;
		for (int i = 0; i <= a.length - 1; i++) {
			currsum = currsum + a[i];
//	            if (currsum > maxsum) { //instead of this line we can use Math.max()
//	                maxsum = currsum;
//            }
//	            
			// or
			maxsum = Math.max(maxsum, currsum);
			if (currsum < 0) {
				currsum = 0;
			}
		}
		System.out.println("Maximum sum = " + maxsum);

	}
}
