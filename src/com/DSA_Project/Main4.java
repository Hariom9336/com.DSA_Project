package com.DSA_Project;

public class Main4 {
    public static void main(String[] args) {
        String str = "    KodNest    Tech";

        System.out.println(str.length());
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());
        System.out.println(str.charAt(2));
        System.out.println(str.trim());

        char[] chArr = str.toCharArray();
        for(char x : chArr) {
            System.out.println(x);
        }

        String[] strAA = str.split("e");
        for(String x : strAA) {
            System.out.println(x);
        }

        System.out.println(str.substring(6));
        System.out.println(str.substring(6,10));
    }
}