package com.graphql.learn.GraphQL.basiccodes;

public class QuickSort {
	public static void main(String[] args) {
		int a[] = { 2, 5, 8, 1, 4, 7, 9, 3 };
		int count=a.length-1;
		QuickSort sort= new QuickSort();
		sort.recursion(a, 0, count);
		sort.print(a);
	}

	int partition(int[] a, int low, int count) {
		int pivote = a[(low + count) / 2]; //middle element will be pivote
//		int pivote = a[low]; //first element will be pivote

		while (low <= count) {
			while (a[low] < pivote) {
				low++;
			}
			while (a[count] > pivote) {
				count--;
			}
			if (low <= count) {
				int temp = a[low];
				a[low] = a[count];
				a[count] = temp;
				low++;
				count--;
			}
		}
		return low;
	}
	
	void recursion(int a[], int low, int count) {
		int pi= partition(a, low, count);
		if(low<pi-1) {
			recursion(a, low, pi-1);
		}if(pi<count) {
			recursion(a, pi, count);
		}
	}
	
	void print(int arr[]) {
		for (int i : arr) {
			System.out.print(i+" ");
		}
	}

}
