package com.graphql.learn.GraphQL.basiccodes;

public class InsertionSort {

	public static void main(String[] args) {
		int[] a = { 3, 23, 543, 65, 32, 65, 7, 86, 8, 2 };
		int temp=0, j;
		
		for (int i = 1; i < a.length; i++) {
			temp=a[i];
			j=i;
			
			while (j>0 && a[j-1]>temp) {
				a[j]=a[j-1];
				j=j-1;
			}
			a[j]=temp;
		}
	
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+" ");
		}

	}
}
