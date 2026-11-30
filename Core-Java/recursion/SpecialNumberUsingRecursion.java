package com.recursion;

public class SpecialNumberUsingRecursion {
	public static void main(String[] args) {
		int n = 59;
		System.out.println(n == (sum(n)+mul(n)));
	}
	public static int sum(int n) {
		if(n<=9) return n;
		return n%10+sum(n/10);
	}
	public static int mul(int n) {
		if(n<=9) return n;
		return n%10*mul(n/10);
	}
}
