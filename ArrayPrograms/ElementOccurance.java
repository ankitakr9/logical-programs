package com.jspider.ArrayPrograms;

import java.util.Arrays;
import java.util.HashMap;
import java.util.stream.Collectors;

public class ElementOccurance {

	public static void main(String[] args) {
		
		int a[]= {10,20,10,20,30};

		//brute force approach time complexity- o(n^2) 
//		//solve brute force approach if asked about solve problem without using predefined function
//		
//		
//						boolean b[]=new boolean[a.length];		
//						for(int i=0;i<=a.length-1;i++) {
//							if(b[i] == false) {
//								int count=1;
//								for(int j=i+1;j<=a.length-1;j++) {
//									if(a[i]==a[j]) {
//										count++;
//										b[j]=true;
//										
//									}
//								}
//								System.out.println(a[i]+ " -> " +count);
//							}
//						}

		
		//using HashMap, we can solve also using LinkedHashMap  but HashMap performance is better than LinkedHashMap
		//LinkedHashMap is give result in order way but HashMap give result in unordered way ,but recommonded is HashMap 
		//time complexity will be o(n)
		//int a[]= {10,20,30,20,10};//ele-key occ-value
		
					   //key  ,//value
//				//LinkedHashMap <Integer,Integer> m=new LinkedHashMap();//o(n)
//				HashMap <Integer,Integer> m=new HashMap();//o(n)
//		        for(int i=0;i<=a.length-1;i++) {
//					m.put(a[i], m.getOrDefault(a[i], 0)+1);
//				}
//				System.out.println(m);
		
		
		//or 
		   //key  ,//value
				//LinkedHashMap <Integer,Integer> m=new LinkedHashMap();//o(n)
				HashMap <Integer,Integer> m=new HashMap();//o(n)
			 for(int i=0;i<=a.length-1;i++) {
				 
					if(m.containsKey(a[i]))
						m.put(a[i], m.get(a[i])+1);
					else
						m.put(a[i], 1);
				}
				System.out.println(m);

		
	
		
		//using stream API- this approach will expect if you have experience of 5 or above years
		
		//Arrays.stream(a).boxed().collect(Collectors.groupingBy(ele-> ele,Collectors.counting())).forEach((k,v)->System.out.println(k+" -> "+v));

	}
}
