package com.jspider.ArrayPrograms;

//if array is sorted then recommanded search is binary search and time complexity will be 0(log n).
//if array is sorted and using linear search it will possible to find but this is not recommanded 
//because time complexity will be more than binary search- time complexity of binary search  will be o(n)
//if array is not sorted then use only linear search if you use binary search it will not work.


public class SearchTargetElemnet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {20,30,40,30};
		//int target =30;
		int target=100;
		int index=linearSearch(a,target);
		if(index==-1) {
			System.out.println("Element not found.");
		}else {
			System.out.println("Element found at "+index+ " index.");
		}

	}
	static int linearSearch(int[] a,int target) {
		for(int i=0;i<a.length-1;i++) {
			if(a[i] == target) {
				return i;
			}
		}
		return -1;
	}

}
