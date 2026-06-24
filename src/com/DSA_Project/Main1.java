package com.DSA_Project;

import java.util.Scanner;
public class Main1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the elements");
		String str = sc.nextLine();
		String [] strArr = str.split(" ");
		int size = strArr.length;
		
		int [] arr = new int[size];
		for(int i=0; i<strArr.length; i++) {
			arr[i] = Integer.parseInt(strArr[i]);
		}
		
	}

}
