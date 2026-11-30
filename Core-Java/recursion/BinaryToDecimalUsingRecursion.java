package com.recursion;

public class BinaryToDecimalUsingRecursion {
	public static void main(String[] args) {
		int n = 110010;
		System.out.println(toDecimal(n,1));
	}
	public static int toDecimal(int n,int s) {
		if(n==0 || n==1) return n;
		return n%10 + toDecimal(n/10,s*2)*2;
	}
}
