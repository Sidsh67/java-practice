package com.data1;

public class InsertionSort {

	public static void main(String...s) {
		
		int[] a= {35,65,22,11,62,};
		
		int j;
		int temp;
		
		for(int i=1;i<a.length;i++) {
			
			j=i;
			temp=a[i];
			
			while(j>0&& temp<a[j-1]) {
				a[j]=a[j-1];
				j=j-1;
				
			}
			a[j]=temp;
		}
		
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+" ");
		}
		
		
	}
	
	
}
