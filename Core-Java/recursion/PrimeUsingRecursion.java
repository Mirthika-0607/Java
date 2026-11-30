package com.recursion;

public class PrimeUsingRecursion {
	public static void main(String[] argv) {
		int num =11;
		System.out.println(isPrime(num,num/2));
	}
	public static boolean isPrime(int n,int d) {
		if(d==1) return true;
		if(n%d == 0) return false;
		return isPrime(n,d-1);
	}
}
