package com.recursion;

public class NeonNumberUsingRecursion {
	public static void main(String[] args) {
		int n = 6;
		System.out.println(n==strong(n*n));
	}
	public static int strong(int n) {
		if(n==0) return n;
		return n%10 + strong(n/10);
	}
}
