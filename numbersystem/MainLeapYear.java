package com.jspider.NumberSystemProgram;

class MainLeapYear{
	public static void main(String[] args) {
		int y=2000;
		if(y%2==0 && y%100 !=0 || y%400==0) {
			System.out.println("Leap Year");
		}
		else 
		{
			System.out.println("Not Leap Year");
		}

	}
	
}




