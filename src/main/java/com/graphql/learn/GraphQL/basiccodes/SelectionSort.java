package com.graphql.learn.GraphQL.basiccodes;

public class SelectionSort {

	public static void main(String[] args) {
		int[] a = { 3, 23, 543, 65, 32, 65, 7, 86, 8, 2 };
		int temp = 0, min;

		for (int i = 0; i < a.length; i++) {
			min = i;
			for (int j = i + 1; j < a.length; j++) {
				if (a[j] < a[min]) {
					min = j;
				}
			}
			temp = a[i];
			a[i] = a[min];
			a[min] = temp;
		}
		System.out.println("Checking result of Selection Sort for int Array");
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}

		
		System.out.println("\nChecking result of Selection Sort for String Array");
		String[] ab = { "Anand", "Abhay", "Ashish", "Arvind", "Ajay", "Akshay" };
		String temp1 = "";

		for (int i = 0; i < ab.length; i++) {
			min = i;
			for (int j = i + 1; j < ab.length; j++) {
				if (ab[j].compareTo(ab[min]) < 0) {
					min = j;
				}
			}
			temp1 = ab[i];
			ab[i] = ab[min];
			ab[min] = temp1;

		}
		for (int i = 0; i < ab.length; i++) {
			System.out.print(ab[i]+" ");
		}
	}

}
