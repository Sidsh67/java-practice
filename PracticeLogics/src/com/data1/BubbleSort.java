package com.data1;

import java.time.Duration;
import java.time.Instant;

public class BubbleSort {

	public static void main(String...s) {
		
		int []a= {65,22,5,45,78,3,11};
		
		int temp=0;
		long startTime = System.currentTimeMillis();
		System.out.println(startTime);
		for(int i=0;i<a.length;i++) {
			
			
			
			for(int j=0;j<a.length-1;j++) {
				if(a[j]>a[j+1]) {
				temp=a[j];
				a[j]=a[j+1];
				a[j+1]=temp;
			}
			}
			
			
		}
		
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+" ");
		}
		long endTime = System.currentTimeMillis();
		System.out.println(endTime);
		
		 Instant pastInstant = Instant.ofEpochMilli(startTime);
	        Instant nowInstant = Instant.ofEpochMilli(endTime);
		System.out.println("diffrence:  "+ Duration.between(pastInstant, nowInstant).getNano());
	}
	
}
