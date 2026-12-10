package com.jspider.ArrayPrograms;

public class MostRepeatedEle {
	public static void main(String[] args) {
		int a[] = { 10, 20,20, 10, 20, 30 ,40};

		
		boolean b[] = new boolean[a.length];
		int maxcount=0;
		int mostrepeat=a[0];

		for (int i = 0; i <= a.length - 1; i++) {
			if (b[i] == false) {
				int count = 1;
				for (int j = i + 1; j <= a.length - 1; j++) {
					if (a[i] == a[j]) {
						count++;
						b[j] = true ;
						

					}
				}
				if (count >maxcount) {
					maxcount=count;
					mostrepeat=a[i];
				
					
			}
			}
		}
		System.out.println(mostrepeat);
	}
}
