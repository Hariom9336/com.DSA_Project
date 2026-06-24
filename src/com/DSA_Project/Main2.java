package com.DSA_Project;

import java.util.Scanner;
public class Main2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size: ");
		int n = sc.nextInt();
		int arr[] = new int[n];
	    System.out.println("Enter array elements:");
		for (int i = 0; i < n; i++) {
		     arr[i] = sc.nextInt();
		   }

		System.out.print("Enter key: ");
		int key = sc.nextInt();
		   if (isSorted(arr)) {
		            
	    int index = binarySearch(arr, key);
		    if (index == -1) {
		                System.out.println("Key not found");
		            } else {
		                System.out.println("Key found at index: " + index);
		            }

		        } else {
		            System.out.println("Array is not sorted. Can't perform binary search.");
		        }
		    }
		    static boolean isSorted(int arr[]) {

		        for (int i = 0; i < arr.length - 1; i++) {

		            if (arr[i] > arr[i + 1]) {
		                return false;
		            }
		        }
		        return true;
		    }
		    static int binarySearch(int arr[], int key) {
		        int low = 0;
		        int high = arr.length - 1;
		        while (low <= high) {
		            int mid = (low + high) / 2;
		            if (arr[mid] == key) {
		                return mid;
		            }
		            else if (key > arr[mid]) {
		                low = mid + 1;
		            }
		            else {
		                high = mid - 1;
		            }
		        }
		        return -1;
		    }
}
