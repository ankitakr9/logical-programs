package com.jspider.ArrayPrograms;

public class MostRepetatedElement {
	public static void main(String[] args) {
		int a[]= {20,30,30,20,20,40};
		boolean b[]=new boolean[a.length];
		int mostRep=a[0];int maxcount=0;
		for(int i=0;i<=a.length-1;i++) {
			if(b[i]==false) {
				int count=1;
				for(int j=i+1;j<=a.length-1;j++) {
					if(a[i]==a[j]) {
						count++;
						b[j]=true;
					}
				}
				if (count > maxcount) {
                    maxcount = count;
                    mostRep = a[i];
                }
			}
		}
		System.out.println("Most repeated element = " + mostRep);
        System.out.println("Count = " + maxcount);
	}
}
