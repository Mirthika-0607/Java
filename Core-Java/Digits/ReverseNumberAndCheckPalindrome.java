package com.Digits;

public class ReverseNumberAndCheckPalindrome {
	public static void main(String[] args) {
		int n = 23;
		int count = 1;
		while(count <= 5) {
			int rev = rev(n);
			int sum = rev+n;
			if(isPalindrome(sum)) {
				System.out.println(sum);
				return;
			}
			n = sum;
			count++;
		}
	}
	public static int rev(int n) {
		if(n <=9) return n;
		int f = (int) Math.pow(10, (n+"").length()-1);
		return n%10*f+ rev(n/10);
	}
	public static boolean isPalindrome(int n) {
		if(n==0) return true;
		int f = (int) Math.pow(10, (n+"").length()-1);
		if(n/f != n%10) return false;
		n/=f;
		n/=10;
		return isPalindrome(n);
	}
}
