package com.recursion;

public class DecimalToBinaryUsingRecursion {
	public static void main(String[] args) {
		int n = 50;
		System.out.println(decimal(n));
	}
	public static int decimal(int n) {
		if(n==0) return n;
		return n%2  + 10*decimal(n/2);
	}
}
