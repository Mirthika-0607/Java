package com.recursion;

public class GCDUsingRecursion {
	public static void main(String[] args) {
		int n1 = 24;
		int n2 = 12;
		System.out.println(gcd(n1,n2));
	}
	public static int gcd(int n1, int n2) {
		if(n2==0) return n1;
		int temp = n1%n2;
		return gcd(n2, temp);
	}
}
