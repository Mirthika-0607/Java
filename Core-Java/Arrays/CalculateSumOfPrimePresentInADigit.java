package com.Arrays;

public class CalculateSumOfPrimePresentInADigit {
	public static void main(String[] args) {
		int n = 323;
		System.out.println(digit(n));
	}
	public static int digit(int n) {
		if(n==0) return 0;
		if(isPrime(n%10))
			return n%10+digit(n/10);
		return digit(n/10);
	}
	public static boolean isPrime(int n) {
		for(int i=2;i<=n/2+1;i++) {
			if(n%i == 0)
				return false;
		}
		return true;
	}
}
