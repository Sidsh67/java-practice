package com.data1;

import java.time.Duration;
import java.time.Instant;

public class SelectionSort {
	public static void main(String...s) {
		
		int []a= {65,22,5,45,78,3,11};
		
		int temp;
		int min;
		
		long startTime = System.currentTimeMillis();
		System.out.println(startTime);
		
		for(int i=0;i<a.length;i++) {
			min=i;
			
			for(int j=i+1;j<a.length;j++) {
				if(a[j]<a[min]) {
					min=j;
				}
				
			}
			temp=a[min];
			a[min]=a[i];
			a[i]=temp;
		}
		System.out.println("final");
		for(int i=0;i<a.length;i++) {
			
			System.out.print(a[i]+",");
		}
		
		long endTime = System.currentTimeMillis();
		System.out.println(endTime);
		
		 Instant pastInstant = Instant.ofEpochMilli(startTime);
	        Instant nowInstant = Instant.ofEpochMilli(endTime);
		System.out.println("diffrence:  "+ Duration.between(pastInstant, nowInstant).getNano());
		
	}

}
