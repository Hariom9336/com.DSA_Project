package com.DSA_Project;

import java.util.Scanner;
public class C {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
//	int [] arr =new int[5];
//	for(int i=0; i<arr.length;i++) {
//		arr[i]=sc.nextInt();
//	}
//	for(int i=0;i<arr.length;i++) {
//		System.out.println(arr[i]);
//	}
		
		
		
		int size=sc.nextInt();
		int [] arr=new int [size];
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		int max = arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				max = arr[i];
			}
		}
		System.out.print("arr[i]");
		
		for(int i=0;i<arr.length;i++) {
			if(i<arr.length-1) {
				System.out.print(", ");
			}
			System.out.println(arr[i] + ", ");
		}
		System.out.println("]");
		System.out.println("Maximun value: " + max);
		sc.close();
		
	}

}
