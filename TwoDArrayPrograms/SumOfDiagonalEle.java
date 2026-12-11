package com.jspider.TwoDArrayPrograms;

public class SumOfDiagonalEle {
	public static void main(String[] args) {
		int a[][] = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
		int sum=0;
		int sum1=0;
		for (int i = 0; i <= a.length - 1; i++) 
		{
			for(int j=0;j<=a[i].length-1;j++)
			{
				if(i==j)
				{
					sum=sum+a[i][j];
				}
				
				else if(i+j==a.length-1) {
					sum1=sum1+a[i][j];				
			}
			}		
		}
		System.out.println("Sum of Primary Diagonal: "+sum);
		System.out.println("Sum of Secondary Diagonal: "+sum1);
		
	}
}
