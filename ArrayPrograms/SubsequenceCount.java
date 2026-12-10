package com.jspider.ArrayPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Given an integer array, find the total number of strictly increasing subsequences of length 3.
public class SubsequenceCount {
		
	/*
	 * public static void main(String[] args) {
	 * 
	 * List<Integer> arr = Arrays.asList(1, 2, 3, 4,5);
	 * 
	 * int n = arr.size(); int count = 0;
	 * 
	 * for (int i = 0; i < n; i++) { for (int j = i + 1; j < n; j++) { for (int k =
	 * j + 1; k < n; k++) {
	 * 
	 * if (arr.get(i) < arr.get(j) && arr.get(j) < arr.get(k)) {
	 * 
	 * count++; } } } }
	 * 
	 * System.out.println("Count: " + count); }
	 */
	
	
	//Another Approach 
	
	/*
	 * public static void main(String[] args) {
	 * 
	 * int[] arr = {1, 2, 3, 4};
	 * 
	 * ArrayList<ArrayList<Integer>> al = new ArrayList<>(); int count = 0;
	 * 
	 * for (int i = 0; i < arr.length - 2; i++) {
	 * 
	 * for (int j = i + 1; j < arr.length - 1; j++) {
	 * 
	 * for (int k = j + 1; k < arr.length; k++) {
	 * 
	 * if (arr[i] < arr[j] && arr[j] < arr[k]) {
	 * 
	 * ArrayList<Integer> temp = new ArrayList<>();
	 * 
	 * temp.add(arr[i]); temp.add(arr[j]); temp.add(arr[k]);
	 * 
	 * al.add(temp); count++; } } } }
	 * 
	 * System.out.println(al); System.out.println("Count: " + count); }
	 */
	
	
	//Another approach
	
	

		public static int countIncreasingSubsequences(int[] arr) {

		    int n = arr.length, mod = 1000000007;
		    long count = 0;

		    for (int j = 0; j < n; j++) {
		        long left = 0, right = 0;

		        for (int i = 0; i < j; i++)
		            if (arr[i] < arr[j]) left++;

		        for (int k = j + 1; k < n; k++)
		            if (arr[k] > arr[j]) right++;

		        count = (count + left * right) % mod;
		    }

		    return (int) count;
		}

		public static void main(String[] args) {

		    int[] arr = {1, 2, 3, 4};

		    System.out.println(countIncreasingSubsequences(arr));
		}


		}

