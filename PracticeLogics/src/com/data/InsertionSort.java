package com.data;

public class InsertionSort {
	
	public static void main(String...s) {
		
		int[] a= {10,2,5,7,3,1};
		
		int j,temp;
		
		for(int i=1;i<a.length;i++) {
			
			temp=a[i];
			
			j=i;
			
			while(j>0 && a[j-1]>temp) {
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
