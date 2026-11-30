package com.recursion;

public class PalindromeUsingRecursion {
	public static void main(String[] args) {
		String string = "madam";
		System.out.println(isPalindrome(string,0,string.length()-1));
	}
	public static boolean isPalindrome(String s,int f, int l) {
		if(f>=l) return true;
		if(s.charAt(l) !=s.charAt(f))  return false;
		return isPalindrome(s, f+1, l-1);
	}
}
