package com.jspider.TwoDArrayPrograms;

public class TransposeMatrix {
	public static void main(String[] args) {
		int a[][] = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
		int temp[][]=new int[a.length][a[0].length];
		for (int i = 0; i <= a.length - 1; i++) 
		{
			for(int j=0;j<=a[i].length-1;j++)
			{
				
					temp[j][i]=a[i][j];//transpose
			}
		}
		for(int i=0;i<=temp.length-1;i++) {
			for(int j=0;j<=temp[i].length-1;j++) {
				System.out.print(temp[i][j]+" ");
			}
			System.out.println();
		}
	}
}
