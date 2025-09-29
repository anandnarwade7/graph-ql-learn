package com.graphql.learn.GraphQL.basiccodes;

public class BubbleSort {
	
	public static void main(String[] args) {

		int[] a = { 3, 23, 543, 65, 32, 65, 7, 86, 8, 2 };
		int temp = 0;

		for (int i = 0; i < a.length; i++) {
			int flag=0;
			for (int j = 0; j < a.length-1-i; j++) {
				if (a[j] > a[j + 1]) {
					temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
					flag=1;
				}
			}
			if (flag==0) {
				break;
			}
		}
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
		System.out.println();
		String[] ab = { "Anand","Abhay", "Ashish", "Arvind" ,"Ajay", "Akshay"};
		String temp1 = "";

		for (int i = 0; i < ab.length; i++) {
			int flag=0;
			for (int j = 0; j < ab.length-1-i; j++) {
				if (ab[j].compareTo(ab[j + 1])>0) {
					temp1 = ab[j];
					ab[j] =ab[j + 1];
					ab[j + 1] = temp1;
					flag=1;
				}
			}
			if (flag==0) {
				break;
			}
		}
		for (int i = 0; i < ab.length; i++) {
			System.out.print(ab[i] + " ");
		}
	}

}
