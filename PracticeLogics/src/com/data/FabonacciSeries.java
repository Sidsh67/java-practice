package com.data;

public class FabonacciSeries {

	public static void main(String...s) {
		int a=0;
		int b=1;
		 System.out.println(a);
//		 int c=a+b;
//		 System.out.println(a);
//		 System.out.println(b);
		 for(int i=0;i<10;i++) {
			 a=b;
			 System.out.println(a);
			
			
			 b=a+b;
			 
		 }
		 
	}
}
